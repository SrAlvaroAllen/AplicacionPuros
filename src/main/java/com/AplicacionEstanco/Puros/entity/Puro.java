package com.AplicacionEstanco.Puros.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Representa los puros existentes en el catálogo del estanco.
 * Contiene la información de cada puro como: nombre, cepo, fortaleza,
 * cepo, etc...
 * 
 * @author Alvaro Allén
 */

@Entity
@Table(name = "Puros")
public class Puro {
    
    /**
     * Identificador único del puro.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPuro;
    
    /**
     * Nombre comercial del puro.
     */
    @Column(name = "Nombre")
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;
    
    /**
     * Nivel de intensidad o forteleza del puro.
     */
    @Column(name = "Fortaleza")
    @Enumerated(EnumType.STRING)
    private Fortaleza fortaleza;
    
    /**
     * Diametro del puro medido en milímetros.
     */
    @Column(name = "Cepo")
    @NotNull(message = "El cepo es obligatorio")
    @Positive(message = "El cepo debe ser mayor que 0")
    private Float cepo;
    
    /**
     * Longitud total del puro expresada en centímetros.
     */
    @Column(name = "Longitud")
    @NotNull(message = "La longitud es obligatoria")
    @Positive(message = "La longitud debe ser mayor que 0")
    private Float longitud;
    
    /**
     * Valoración o nota profesional del puro.
     */
    @Column(name = "NotaProfesional")
    private String notaProfesional;
    
    /**
     * Precio de venta del puro.
     */
    @Column(name = "Precio")
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor que 0")
    private Float precio;
    
    /**
     * Estado actual del puro dentro del catálogo.
     */
    @Column(name = "Estado")
    @Enumerated(EnumType.STRING)
    private Estado estado;
    
    /**
     * Nombre o ruta de la imagen asociada al puro.
     */
    @Column(name = "Imagen")
    private String imagenURL;
    
    /**
     * Recomendaciones de maridaje para acompañar el consumo del puro.
     */
    @Column(name = "Maridaje")
    private String maridaje;
    
    /**
     * Tiempo estimado de consumo del puro, expresado en minutos.
     */
    @Column(name = "TiempoConsumo")
    @NotNull(message = "El tiempo de consumo es obligatorio")
    @Positive(message = "El tiempo de consumo debe ser positivo")
    private int tiempoConsumo;
    
    /**
     * Descripción del proceso de elaboración del puro.
     */
    @Column(name = "Elaboracion")
    private String elaboracion;
    
    /**
     * Hoja exterior que recubre el puro.
     */
    @Column(name = "Capa")
    @NotBlank(message = "La capa del producto es obligatoria")
    private String capa;
    
    /**
     * Hoja intermedia que envuelve la tripa del puro.
     */
    @Column(name = "Capote")
    @NotBlank(message = "El capote del producto es obligatorio")
    private String capote;
    
    /**
     * Mezcla de hojas de tabaco que constituye el interior del puro.
     */
    @Column(name = "Tripa")
    @NotBlank(message = "La tripa del producto es obligatoria")
    private String tripa;
    
    /**
     * Marca comercial a la que pertenece el puro.
     */
    @ManyToOne
    @JoinColumn(name = "IdMarca", nullable = false)
    private Marca marca;
    
    /**
     * País de origen del puro.
     */
    @ManyToOne
    @JoinColumn(name = "IdPais", nullable = false)
    private Pais pais;
    
    /**
     * Vitola o formato del puro.
     */
    @ManyToOne
    @JoinColumn(name = "IdVitola", nullable = false)
    private Vitola vitola;

    public Puro() {
    }

    public Puro(String nombre, Fortaleza fortaleza, Float cepo, Float longitud, String notaProfesional, Float precio, Estado estado, String imagenURL, String maridaje, int tiempoConsumo, String elaboracion, String capa, String capote, String tripa, Marca marca, Pais pais, Vitola vitola) {
        this.nombre = nombre;
        this.fortaleza = fortaleza;
        this.cepo = cepo;
        this.longitud = longitud;
        this.notaProfesional = notaProfesional;
        this.precio = precio;
        this.estado = estado;
        this.imagenURL = imagenURL;
        this.maridaje = maridaje;
        this.tiempoConsumo = tiempoConsumo;
        this.elaboracion = elaboracion;
        this.capa = capa;
        this.capote = capote;
        this.tripa = tripa;
        this.marca = marca;
        this.pais = pais;
        this.vitola = vitola;
    }

    public Puro(Long idPuro, String nombre, Fortaleza fortaleza, Float cepo, Float longitud, String notaProfesional, Float precio, Estado estado, String imagenURL, String maridaje, int tiempoConsumo, String elaboracion, String capa, String capote, String tripa, Marca marca, Pais pais, Vitola vitola) {
        this.idPuro = idPuro;
        this.nombre = nombre;
        this.fortaleza = fortaleza;
        this.cepo = cepo;
        this.longitud = longitud;
        this.notaProfesional = notaProfesional;
        this.precio = precio;
        this.estado = estado;
        this.imagenURL = imagenURL;
        this.maridaje = maridaje;
        this.tiempoConsumo = tiempoConsumo;
        this.elaboracion = elaboracion;
        this.capa = capa;
        this.capote = capote;
        this.tripa = tripa;
        this.marca = marca;
        this.pais = pais;
        this.vitola = vitola;
    }
    
    public Long getIdPuro() {
        return idPuro;
    }

    public void setIdPuro(Long idPuro) {
        this.idPuro = idPuro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Fortaleza getFortaleza() {
        return fortaleza;
    }

    public void setFortaleza(Fortaleza fortaleza) {
        this.fortaleza = fortaleza;
    }

    public Float getCepo() {
        return cepo;
    }

    public void setCepo(Float cepo) {
        this.cepo = cepo;
    }

    public Float getLongitud() {
        return longitud;
    }

    public void setLongitud(Float longitud) {
        this.longitud = longitud;
    }

    public String getNotaProfesional() {
        return notaProfesional;
    }

    public void setNotaProfesional(String notaProfesional) {
        this.notaProfesional = notaProfesional;
    }

    public Float getPrecio() {
        return precio;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getImagenURL() {
        return imagenURL;
    }

    public void setImagenURL(String imagenURL) {
        this.imagenURL = imagenURL;
    }

    public String getMaridaje() {
        return maridaje;
    }

    public void setMaridaje(String maridaje) {
        this.maridaje = maridaje;
    }

    public int getTiempoConsumo() {
        return tiempoConsumo;
    }

    public void setTiempoConsumo(int tiempoConsumo) {
        this.tiempoConsumo = tiempoConsumo;
    }

    public String getElaboracion() {
        return elaboracion;
    }

    public void setElaboracion(String elaboracion) {
        this.elaboracion = elaboracion;
    }

    public String getCapa() {
        return capa;
    }

    public void setCapa(String capa) {
        this.capa = capa;
    }

    public String getCapote() {
        return capote;
    }

    public void setCapote(String capote) {
        this.capote = capote;
    }

    public String getTripa() {
        return tripa;
    }

    public void setTripa(String tripa) {
        this.tripa = tripa;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public Vitola getVitola() {
        return vitola;
    }

    public void setVitola(Vitola vitola) {
        this.vitola = vitola;
    }

    @Override
    public String toString() {
        return "Puro{" + "idPuro=" + idPuro + ", nombre=" + nombre + ", fortaleza=" + fortaleza + ", cepo=" + cepo + ", longitud=" + longitud + ", notaProfesional=" + notaProfesional + ", precio=" + precio + ", estado=" + estado + ", imagenURL=" + imagenURL + ", maridaje=" + maridaje + ", tiempoConsumo=" + tiempoConsumo + ", elaboracion=" + elaboracion + ", capa=" + capa + ", capote=" + capote + ", tripa=" + tripa + ", marca=" + marca + ", pais=" + pais + ", vitola=" + vitola + '}';
    }
    
}
