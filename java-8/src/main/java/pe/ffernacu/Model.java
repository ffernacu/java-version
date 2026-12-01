package pe.ffernacu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //genera el constructor sin parametros
@AllArgsConstructor
@NoArgsConstructor //evita generar el constructor sin parametros
public class Model {
    private Integer id;
    private String name;
}
