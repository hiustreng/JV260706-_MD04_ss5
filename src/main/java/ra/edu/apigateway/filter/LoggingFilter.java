package ra.edu.apigateway.filter;


import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 1. Lấy thông tin Path của Request
        String path = exchange.getRequest().getURI().getPath();

        // 2. In ra Console đúng định dạng yêu cầu
        System.out.println("Incoming request to: " + path);

        // 3. Cho phép Request đi tiếp đến Service đích
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        // Độ ưu tiên cao nhất (-1) để chạy trước các filter khác
        return -1;
    }
}