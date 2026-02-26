package game3d;

import java.util.Enumeration;
import javax.media.j3d.Alpha;
import javax.media.j3d.Behavior;
import javax.media.j3d.Morph;
import javax.media.j3d.WakeupOnElapsedFrames;

public class MorphingBehavior3D extends Behavior {
    
    private Morph morph;
    private Alpha alpha;

    // Construtor
    public MorphingBehavior3D(Morph m, Alpha a) {
        this.morph = m;
        this.alpha = a;
    }

    @Override
    public void initialize() {
        // Iniciar logo o comportamento
        wakeupOn(new WakeupOnElapsedFrames(0));
    }

    @Override
    public void processStimulus(Enumeration enumeration) {
        // O valor do alpha varia entre 0.0 e 1.0 dependendo do tempo
        double val = alpha.value();
        
        // Como vamos usar apenas 2 geometrias (Alta e Baixa), precisamos de 2 pesos
        double[] weights = new double[2];
        
        // Define os pesos inversos para fazer a transição suave
        // Quando val é 0: 100% da forma 0, 0% da forma 1
        // Quando val é 1: 0% da forma 0, 100% da forma 1
        weights[0] = 1.0 - val;
        weights[1] = val;

        // Aplica os pesos ao objeto Morph
        morph.setWeights(weights);
        
        // Garante que o método volta a correr no próximo frame
        wakeupOn(new WakeupOnElapsedFrames(0));
    }
}