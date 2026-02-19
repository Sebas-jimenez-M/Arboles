/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sjjm.arboles;

import Clases.Nodo;

/**
 *
 * @author sebai
 */
public class Arboles {

    public static void main(String[] args) {

        /*Nodo raiz = new Nodo("C:/");
        
        //creamosn dos carpetas inferiores
        Nodo carpetaFotos = new Nodo("Fotos");
        Nodo carpetaDocumentos = new Nodo("Documentos");
        
        //conectar nodos
        raiz.agregarHIjo(carpetaFotos);
        raiz.agregarHIjo(carpetaDocumentos);
        
        //dentro de carpeta fotos debo crear dos imagenes
        
        carpetaFotos.agregarHIjo(new Nodo("ola.png"));
        carpetaFotos.agregarHIjo(new Nodo("playa.png"));
    
        //estructura
        raiz.imprimirHijos("");*/
        
        System.out.println("Arbol genealogico de Ivan:");
        Nodo arbolGenealogico = new Nodo("abuela - Carmen");
        
        //creo abuela
       
        
        //creo tios
        Nodo Mar = new Nodo("Tio-Mar");//1
        Nodo Lulu = new Nodo("Tia-Lulu");//2
        Nodo Javas = new Nodo("Tio-Javas");//3
        Nodo Lupe = new Nodo("Tia-Lupe");//4
        Nodo Juana = new Nodo("Tia-Juana");//5
        Nodo Beto = new Nodo("Tio-Beto");//6
        Nodo Irma = new Nodo("Tia-Irma");//7
        Nodo Noemi = new Nodo("Mama-Noemi");//8
        Nodo Maya = new Nodo("Tia-Maya"); //9
        Nodo Erick = new Nodo("Tio-Erick"); //10
        Nodo Came = new Nodo("Tia-Came");//11
        Nodo Pachis = new Nodo("Tio-Pachis");//12
        
        
        //agrego a abuela
        arbolGenealogico.agregarHIjo(Mar);
        arbolGenealogico.agregarHIjo(Lulu);
        arbolGenealogico.agregarHIjo(Javas);
        arbolGenealogico.agregarHIjo(Lupe);
        arbolGenealogico.agregarHIjo(Juana);
        arbolGenealogico.agregarHIjo(Beto);
        arbolGenealogico.agregarHIjo(Irma);
        arbolGenealogico.agregarHIjo(Noemi);
        arbolGenealogico.agregarHIjo(Maya);
        arbolGenealogico.agregarHIjo(Erick);
        arbolGenealogico.agregarHIjo(Came);
        arbolGenealogico.agregarHIjo(Pachis);
        
        
        //creo hijos de tio Mar
        Nodo L = new Nodo("Prima-Laura");
        Nodo D = new Nodo("Primo-Denis");
        Nodo M = new Nodo("Primo-Martin");
        Nodo A = new Nodo("Primo-Aranza");
        Nodo P = new Nodo("Primo-epe");
        
        //los agrego
        Mar.agregarHIjo(L);
        Mar.agregarHIjo(D);
        Mar.agregarHIjo(M);
        Mar.agregarHIjo(A);
        Mar.agregarHIjo(P);
        
        
        //creo hijos de tio Lupe
        Nodo Ma = new Nodo("Primo-Manolo");
        Nodo Ch = new Nodo("Primo-Chuy");
        Nodo Cl = new Nodo("Prima-Clau");
        Nodo El = new Nodo("Prima-Eliza");
        //los agrego
        Lulu.agregarHIjo(Ma);
        Lulu.agregarHIjo(Ch);
        Lulu.agregarHIjo(Cl);
        Lulu.agregarHIjo(El);

        //creo hijos de tio Javas
        Nodo pa  = new Nodo("Primo-Paco");
        Nodo w = new Nodo("Primo-wicho");
        Nodo R = new Nodo("Primo-rosi");
        //los agrego
        Javas.agregarHIjo(pa);
        Javas.agregarHIjo(w);
        Javas.agregarHIjo(R);

        //creo hijos de tia Lupe
        Nodo ch = new Nodo("Primo-Chuy");
        Nodo al = new Nodo("Primo-Alex");
        Nodo  mo= new Nodo("Prima-Monse");
        Nodo  fe= new Nodo("Primo-Fer");


        Lupe.agregarHIjo(ch);
        Lupe.agregarHIjo(al);
        Lupe.agregarHIjo(fe);
        Lupe.agregarHIjo(mo);


        //crar hijos tia juana
        Nodo x = new Nodo("Primo-Xime");
        Nodo d = new Nodo("Prima-David");
        Nodo c = new Nodo("Prima-Cami");
        Nodo n = new Nodo("Prima-Nati");

        Juana.agregarHIjo(x);
        Juana.agregarHIjo(d);
        Juana.agregarHIjo(c);
        Juana.agregarHIjo(n);

        //crfear hijos tio beto

        Nodo be = new Nodo("Primo-Betin");
        Nodo an = new Nodo("Prima-Ana");
        Nodo pao = new Nodo("Prima-Pao");
        Nodo pu = new Nodo("Prima-Puca");

        Beto.agregarHIjo(be);
        Beto.agregarHIjo(pao);
        Beto.agregarHIjo(pu);
        Beto.agregarHIjo(an);

        //Crear hijos irma

        Nodo so = new Nodo("Prima-Sofia");
        Nodo alo = new Nodo("Primo-Aloso");

        Irma.agregarHIjo(alo);
        Irma.agregarHIjo(so);

        //crar hijos mama

        Nodo se =new Nodo("Yo-sebas");

        Noemi.agregarHIjo(se);

        //no tiene y fallecido
        Nodo fa = new Nodo("Fallecid@");
        Nodo no = new Nodo("No tiene");

        Maya.agregarHIjo(no);
        El.agregarHIjo(fa);

        //Hijos came

        Nodo ra = new Nodo("Primo-Ramon");
        Nodo ango = new Nodo("Primo-Angel");

        Came.agregarHIjo(ra);
        Came.agregarHIjo(ango);

        //hijo ramon
        Nodo emi = new Nodo("Sobrino-Emi");
        ra.agregarHIjo(emi);

        //hijos pachis

        Nodo alon = new Nodo("Prima-Alo");
        Nodo ali = new Nodo("Prima-Alison");

        Pachis.agregarHIjo(alon);
        Pachis.agregarHIjo(ali);

            //hay mas sobrinos pero solo puse uno
        arbolGenealogico.imprimirHijos("");

    }
}
