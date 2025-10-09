package pe.com.johimesa.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Review {
    private String comment;
    private Integer score;
}
