package mx.com.categoria.infrastructure.adapter.in.web;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse<T> {
    private String code;
    private String message;
    @Builder.Default
    private Long timestamp = new Date().getTime();
    private T data;

    public static <T> GenericResponse<T> success(T data, String message) {
        return GenericResponse.<T>builder()
                .code("200")
                .message(message)
                .data(data)
                .build();
    }

    public static <T> GenericResponse<T> error(String code, String message) {
        return GenericResponse.<T>builder()
                .code(code)
                .message(message)
                .build();
    }
}
