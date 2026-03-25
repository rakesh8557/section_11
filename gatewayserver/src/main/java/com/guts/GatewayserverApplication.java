package com.guts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

import static org.springframework.cloud.gateway.support.RouteMetadataUtils.CONNECT_TIMEOUT_ATTR;
import static org.springframework.cloud.gateway.support.RouteMetadataUtils.RESPONSE_TIMEOUT_ATTR;

@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				.route(p -> p
						.path("/gutsbank/accounts/**")
						.filters(f -> f.rewritePath("/gutsbank/accounts/(?<segment>.*)", "/${segment}")
								.addResponseHeader("X-Response-Time", LocalDateTime.now().toString())
								.circuitBreaker(config -> config.setName("AccountCircuitBreaker")
										.setFallbackUri("forward:/contactSupport")))
						.metadata(RESPONSE_TIMEOUT_ATTR, 2000)
						.metadata(CONNECT_TIMEOUT_ATTR, 2000)
						.uri("lb://ACCOUNTS"))
				.route(p -> p
						.path("/gutsbank/loans/**")
						.filters(f -> f.rewritePath("/gutsbank/loans/(?<segment>.*)", "/${segment}")
								.addResponseHeader("X-Response-Time", LocalDateTime.now().toString()))
						.metadata(RESPONSE_TIMEOUT_ATTR, 2000)
						.metadata(CONNECT_TIMEOUT_ATTR, 2000)
						.uri("lb://LOANS"))
				.route(p -> p
						.path("/gutsbank/cards/**")
						.filters(f -> f.rewritePath("/gutsbank/cards/(?<segment>.*)", "/${segment}")
								.addResponseHeader("X-Response-Time", LocalDateTime.now().toString())
								.requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
										.setKeyResolver(userKeyResolver())))
						.uri("lb://CARDS"))
				.build();

	}

	@Bean
	public RedisRateLimiter redisRateLimiter() {
		return new RedisRateLimiter(1, 1, 1);
	}

	@Bean
	KeyResolver userKeyResolver() {
		return exchange -> Mono.justOrEmpty(exchange.getRequest().getQueryParams().getFirst("user"))
				.defaultIfEmpty("Anonymous");
	}

}
