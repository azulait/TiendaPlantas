package api_bbd.bunker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categorias;
    private Integer precio;
    private Integer stock;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String imagen;

    @Column(columnDefinition = "TEXT")
    private String blog;

    @Column(columnDefinition = "TEXT")
    private String consejo;

    // Constructores
    public Producto() {}

    public Producto(String nombre, String categorias, Integer precio, Integer stock,
                    String descripcion, String imagen, String blog, String consejo) {
        this.nombre = nombre;
        this.categorias = categorias;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.blog = blog;
        this.consejo = consejo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCategorias() { return categorias; }
    public void setCategorias(String categorias) { this.categorias = categorias; }

    public Integer getPrecio() { return precio; }
    public void setPrecio(Integer precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public String getBlog() { return blog; }
    public void setBlog(String blog) { this.blog = blog; }

    public String getConsejo() { return consejo; }
    public void setConsejo(String consejo) { this.consejo = consejo; }
}