package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    private Long code;
    private String msg;
    private Object data;

    public static Result success(String msg) {
        return new Result(0L, msg, null);
    }

    public static Result success(String msg, Object data) {
        return new Result(0L, msg, data);
    }

    public static Result error(String msg) {
        return new Result(1L, msg, null);
    }

    public static Result error(String msg, Object data) {
        return new Result(1L, msg, data);
    }
}
