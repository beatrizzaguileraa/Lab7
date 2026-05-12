public class sismo {
    private string region;
    private string epicentro;
    private float magnitud;

    public sismo(string region, string epicentro, float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }

    @override
    public string tostring() {
        return "sismo en " + region + " (epicentro: " + epicentro + ") - magnitud: " + magnitud;
    }
}
