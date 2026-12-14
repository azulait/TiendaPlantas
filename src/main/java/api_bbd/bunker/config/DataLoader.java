package api_bbd.bunker.config;

import api_bbd.bunker.model.Producto;
import api_bbd.bunker.model.Usuario;
import api_bbd.bunker.repository.ProductoRepository;
import api_bbd.bunker.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productoRepository.count() == 0) {
            cargarProductos();
        }
        cargarAdmin();
    }

    private void cargarAdmin() {
        String emailAdmin = "admin@correo.cl";

        if (usuarioRepository.findByEmail(emailAdmin).isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador Raíz Viva");
            admin.setEmail(emailAdmin);
            admin.setPassword("admin123");
            admin.setEsAdmin(true);
            admin.setAvatar("");
            admin.setTelefono("+56 9 0000 0000");
            admin.setRegion("Región Metropolitana de Santiago");
            admin.setComuna("Santiago");

            usuarioRepository.save(admin);
            System.out.println("✅ Usuario admin creado: " + emailAdmin + " / admin123");
        }
    }

    private void cargarProductos() {
        Producto p1 = crearProducto(
                "Monstera Deliciosa",
                "Plantas de Interior",
                14990,
                12,
                "Planta tropical de hojas grandes y caladas. Requiere luz indirecta brillante.",
                "https://images.unsplash.com/photo-1614594975525-e45190c55d0b?w=500",
                "Originaria de las selvas tropicales de Centroamérica, la Monstera Deliciosa es famosa por los cortes naturales en sus hojas, llamados fenestraciones. Estos aparecen a medida que la planta madura y recibe buena iluminación indirecta.",
                "Limpia sus hojas con un paño húmedo una vez al mes para retirar el polvo y riega solo cuando los primeros 3 cm de tierra estén secos."
        );

        Producto p2 = crearProducto(
                "Sansevieria (Lengua de Suegra)",
                "Plantas de Interior",
                9990,
                20,
                "Purificadora de aire y muy resistente. Tolera poca luz y riegos espaciados.",
                "https://images.unsplash.com/photo-1593482892290-f54927ae1bb6?w=500",
                "La Sansevieria es una de las plantas más recomendadas para interiores porque libera oxígeno incluso durante la noche y se adapta tanto a habitaciones luminosas como a rincones con semisombra.",
                "Evita el exceso de agua: es la principal causa de pudrición de sus raíces. En invierno basta con regarla cada 3 semanas."
        );

        Producto p3 = crearProducto(
                "Echeveria Elegans",
                "Suculentas y Cactus",
                4500,
                25,
                "Suculenta en forma de roseta con tonos verde azulado, ideal para ventanas soleadas.",
                "https://images.unsplash.com/photo-1459411552884-841db9b3cc2a?w=500",
                "Las suculentas almacenan agua en sus hojas carnosas para sobrevivir en climas áridos. La Echeveria Elegans forma rosetas compactas que pueden tomar bordes rosados cuando reciben sol directo de la mañana.",
                "Usa un sustrato con buen drenaje (mezcla de tierra con perlita o arena gruesa) y riega directo a la base sin mojar el centro de la roseta."
        );

        Producto p4 = crearProducto(
                "Lavanda Inglesa",
                "Plantas de Exterior",
                6990,
                15,
                "Arbusto aromático de flores lilas, resistente al sol directo y atrayente de polinizadores.",
                "https://images.unsplash.com/photo-1499002238440-d264edd596ec?w=500",
                "La lavanda no solo decora balcones y jardines con su aroma relajante, también ayuda a repeler mosquitos de forma natural y atrae abejas que benefician a tus demás plantas.",
                "Ubícala donde reciba al menos 6 horas de sol directo al día y poda las flores secas al terminar la temporada para estimular nuevos brotes."
        );

        Producto p5 = crearProducto(
                "Pothus (Potus Dorado)",
                "Plantas de Interior",
                7990,
                18,
                "Planta colgante de crecimiento rápido con hojas en forma de corazón.",
                "https://images.unsplash.com/photo-1596724878582-76f1a8fdc24f?w=500",
                "El Pothus es ideal para estanterías altas o maceteros colgantes. Sus ramas crecen con facilidad y puedes reproducirlo simplemente cortando un tallo con nudo y poniéndolo en agua.",
                "Si notas que pierde el tono amarillento de sus hojas, acércalo a una ventana con más luz indirecta."
        );

        Producto p6 = crearProducto(
                "Ficus Lyrata",
                "Plantas de Interior",
                24990,
                8,
                "Árbol de interior de gran porte con hojas anchas en forma de violín.",
                "https://images.unsplash.com/photo-1545241047-6083a3684587?w=500",
                "El Ficus Lyrata es una de las plantas favoritas en decoración por su presencia escultural. Le gustan los espacios estables, bien iluminados y lejos de corrientes de aire frío.",
                "Evita moverlo constantemente de lugar; solo gira el macetero un cuarto de vuelta cada dos semanas para que crezca derecho."
        );

        productoRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6));
        System.out.println("✅ Plantas cargadas exitosamente.");
    }

    private Producto crearProducto(String nombre, String categorias, Integer precio, Integer stock,
                                   String descripcion, String imagen, String blog, String consejo) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCategorias(categorias);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setDescripcion(descripcion);
        p.setImagen(imagen);
        p.setBlog(blog);
        p.setConsejo(consejo);
        return p;
    }
}