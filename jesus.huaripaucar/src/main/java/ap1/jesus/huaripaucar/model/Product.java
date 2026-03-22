package ap1.jesus.huaripaucar.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Document(collection = "product")
public class Product {

    @Id
    @Field("_id")
    private String id;            

    private String nombre;        
    private String descripcion;    
    private String categoria;     
    private String marca;        
    private String serie;      
    private Double precio;     
    private Integer stock;          
    private String estado;         

}