import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Produto {
    private Integer code;
    private String name;
    private Double preecing;

    public void getCode(int code){
        this.code = code;
    }
    public void  getName(String name){
        this.name = name;
    }
    public void  getPreecing(Double preecing){
        this.preecing = preecing;
    }


}


