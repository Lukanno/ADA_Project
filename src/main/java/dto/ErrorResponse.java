package dto;

import java.util.List;

public class ErrorResponse {
    public int status;
    public String title;
    public List<String> errors;

    public ErrorResponse(int status, String title, List<String> errors) {
        this.status = status;
        this.title = title;
        this.errors = errors;
    }
}