public class Personaje {

    private String nombre;
    private int nivel;
    private int experiencia;
    private int vida;
    private boolean vivo;

    // Constructor vacío
    public Personaje() {
    }

    // Constructor
    public Personaje(String nombre, int nivel, int experiencia, int vida, boolean vivo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vida = vida;
        this.vivo = vivo;
    }

    // Get y Set

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    // Métodos

    public void ganarExperiencia() {
        experiencia += 10;
    }

    public void subirNivel() {
        nivel++;
        experiencia = 0;
    }

    public void recibirDanio() {
        vida -= 15;

        if (vida <= 0) {
            vida = 0;
            vivo = false;
        }
    }

    public void curarse() {
        vida += 20;
    }

    public String mostrarEstado() {
        return "Personaje\n" +
                "   nombre='" + nombre + '\n' +
                "   nivel=" + nivel + '\n' +
                "   experiencia=" + experiencia + '\n' +
                "   vida=" + vida + '\n' +
                "   vivo=" + vivo + '\n';
    }

}
