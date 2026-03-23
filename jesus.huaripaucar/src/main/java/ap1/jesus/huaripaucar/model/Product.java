package ap1.jesus.huaripaucar.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("product")
public class Product {

    @Id
    @Column("id")
    private String id;             

    @Column("nombre")
    private String nombre;      

    @Column("descripcion")
    private String descripcion;     

    @Column("categoria")
    private String categoria;       

    @Column("marca")
    private String marca;      

    @Column("serie")
    private String serie;           

    @Column("precio")
    private Double precio;         

    @Column("stock")
    private Integer stock;          

    @Column("estado")
    private String estado;          

}