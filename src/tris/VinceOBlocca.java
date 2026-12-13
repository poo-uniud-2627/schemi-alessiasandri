// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;
import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie,
 * in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci
 * giocasse lui,
 * vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c))
                            valide.add(new Mossa(rg, cg, r, c));
                    }
                }
            }
        }
        Segno turno = partita.getTurno();
        Mossa vittoriaPiccola = null;
        Mossa blocco = null;

        for (int i = 0; i < valide.size(); i++) {
            Mossa mossa = valide.get(i);

            if (vincePiccolo(partita, mossa, turno)) {
                if (vinceGrande(partita, mossa, turno)) {
                    return mossa;
                }
                vittoriaPiccola = mossa;
            } else if (vincePiccolo(partita, mossa, turno.altro())) {
                blocco = mossa;
            }
        }

        if (vittoriaPiccola != null)
            return vittoriaPiccola;
        if (blocco != null)
            return blocco;
        return valide.get(0);
    }

    private boolean vincePiccolo(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno valore = partita.get(mossa.rigaGrande(),
                        mossa.colonnaGrande(), r, c);

                if (valore != null) {
                    copia.metti(r, c, valore);
                }
            }
        }

        copia.metti(mossa.riga(), mossa.colonna(), segno);
        return copia.tris() == segno;
    }

    private boolean vinceGrande(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno vincitore = partita.getVincitore(r, c);

                if (vincitore != null) {
                    copia.metti(r, c, vincitore);
                }
            }
        }

        copia.metti(mossa.rigaGrande(), mossa.colonnaGrande(), segno);
        return copia.tris() == segno;
    }
}
