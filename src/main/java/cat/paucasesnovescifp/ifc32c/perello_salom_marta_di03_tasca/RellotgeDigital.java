
package cat.paucasesnovescifp.ifc32c.perello_salom_marta_di03_tasca;
import javax.swing.Timer;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;



public class RellotgeDigital extends JLabel implements Serializable  {
    private boolean format24 = true;
    private boolean alarmaActivada = false;
    private int horaAlarma;
    private int minutAlarma;
    private String missatgeAlarma = "ALARMA ACTIVADA!";
    private boolean alarmaJaActivada = false;
    
    private List<AlarmaListener> listeners = new ArrayList<>();
    
    public RellotgeDigital(){
        //config timer
        Timer timer = new Timer(1000, new ActionListener()){
            @Override
            public void actionPerformed(ActionEvent e){
                actualitzarHora();
            }
        });
        timer.start();
        actualitzarHora();
    }
    
    //metode per actualitzar s'hora cada segon i comprovar si sa alarma ha estat activada
    private void actualitzarHora(){
        LocalTime ara = LocalTime.now();
        DateTimeFormatter formatter;
        
        if (format24) { 
            formatter = DateTimeFormatter.ofPattern("HH:mm:ss"); 
        } else { 
            formatter = DateTimeFormatter.ofPattern("hh:mm:ss a"); 
        } 
        setText(ara.format(formatter));
    if (alarmaActivada){
        if (ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma){
            if(!alarmaJaActivada){
                alarmaJaActivada = true;
                llancarEsdevenimentAlarma();
            }
        } else {
            alarmaJaActivada = false;
            
        }
    }
}
    public synchronized void addAlarmaListener(AlarmaListener l){
        listeners.add(1);
    }
    private void llancarEsdevenimentAlarma(){
        AlarmaEvent ev = new AlarmaEvent(this, missatgeAlarma);
        for (AlarmaListener l : listeners){
            l.soaAlarma(ev);
        }
    }
    public boolean isFormat24() { 
        return format24; 
    } 
    
    public void setFormat24(boolean format24) { 
        this.format24 = format24; 
        actualitzarHora();
    } 
    
    public boolean isAlarmaActivada() {
        return alarmaActivada; 
    } 
    
    public void setAlarmaActivada(boolean alarmaActivada) { 
        this.alarmaActivada = alarmaActivada; 
    } 
    
    public int getHoraAlarma() { 
        return horaAlarma;
    }
    public void setHoraAlarma(int horaAlarma) { 
        this.horaAlarma = horaAlarma; 
    } 
    
    public int getMinutAlarma() { 
        return minutAlarma; 
    } public void setMinutAlarma(int minutAlarma) { 
        this.minutAlarma = minutAlarma; } 
    public String getMissatgeAlarma() { 
        return missatgeAlarma; 
    } public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma; } 
}