package com.fisiofino;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fisiofino.model.MalaltiaPacient;
import com.fisiofino.model.Pacient;

/**
 * Llegeix un XML amb DOM i en mostra el contingut sense conèixer-ne l'estructura.
 *
 * Important: amb DOM, builder.parse() llegeix TOT el fitxer i construeix l'arbre
 * sencer en memòria. Només després el recorrem i el mostrem.
 */
public class LectorXML {
    static Pacient p;

    static MalaltiaPacient mp;

    static String medicament;
    static String dosi;
    static String frequencia;
    static boolean tractamentAcabat;

    public static List<Pacient> llegirPacients(Path entradaXML) throws IOException, ParserConfigurationException, SAXException {
            Document doc = obtenirDocument(entradaXML);
            Element arrel = doc.getDocumentElement();
            List<Pacient> pacients = new ArrayList<>();

            // Comencem el recorregut recursiu per l'arrel, al nivell 0
            recorrer(arrel, 0,pacients,new ArrayList<>());
            return pacients;
    }

    public static List<MalaltiaPacient> llegirMalalties(Path entradaXML) throws IOException, ParserConfigurationException, SAXException {
            Document doc = obtenirDocument(entradaXML);
            Element arrel = doc.getDocumentElement();
            List<MalaltiaPacient> malalties = new ArrayList<>();

            // Comencem el recorregut recursiu per l'arrel, al nivell 0
            recorrer(arrel, 0,new ArrayList<>(),malalties);
            return malalties;
    }

    /**
     * Carrega el fitxer XML (Path de NIO) i retorna l'arbre DOM.
     * parse() no accepta un Path, per això li passem un InputStream de NIO.
     */
    public static Document obtenirDocument(Path entradaXML)
            throws IOException, ParserConfigurationException, SAXException {

        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();

        try (InputStream is = Files.newInputStream(entradaXML)) {
            Document doc = builder.parse(is);
            doc.getDocumentElement().normalize();   // fusiona nodes de text adjacents
            return doc;
        }
    }

    /**
     * Recorre recursivament l'arbre a partir d'un node.
     *  - Cas base 1: el node no és un element (text de la indentació) -> no fem res.
     *  - Cas base 2: element fulla (només conté text) -> el mostrem i tornem.
     *  - Cas recursiu: element pare -> el mostrem i explorem els seus fills.
     *
     * node:   node que estem visitant
     * nivell: profunditat dins l'arbre (0 = arrel, 1 = registres com <alumne>...,
     *                                   2 = registres com <nom>)
     */
    public static void recorrer(Node node, int nivell, List<Pacient> pacients, List<MalaltiaPacient> malPacients) {

        // Cas base 1: només tractem elements; els nodes de text de la indentació s'ignoren
        if (node.getNodeType() != Node.ELEMENT_NODE) return;

        String nomNode = node.getNodeName();

        // Afegim els atributs de l'element (p. ex. id), sigui quin sigui el seu nom
        NamedNodeMap atributs = node.getAttributes();
        for (int i = 0; i < atributs.getLength(); i++) {
            Node at = atributs.item(i);
            String nomAt = at.getNodeName();
            String valor = at.getTextContent();

            if (nomNode.equals("telecom") && nomAt.equals("value") && p != null) {
                if (valor.startsWith("tel:")) {
                    p.setTelephone(valor.substring(4));
                } else if (valor.startsWith("mailto:")) {
                    p.setEmail(valor.substring(7));
                }
            }

            if (nomNode.equals("birthTime") && nomAt.equals("value") && p != null) {
                p.setBirthDate(LocalDate.parse(valor, DateTimeFormatter.BASIC_ISO_DATE));
            }

            if (nomNode.equals("administrativeGenderCode") && nomAt.equals("code") && p != null) {
                p.setGender(valor);
            }

            if (nomNode.equals("code") && nomAt.equals("code") && mp != null) {
                mp.setCode(valor);
            }
        }

        // Cas base 2: element fulla (nom, cognoms...) -> mostrem nom i text a la mateixa línia
        if (esFulla(node)) {
            String text = node.getTextContent().trim();

            if (p != null) {
                if (nomNode.equals("given")) {
                    p.setGivenName(text);
                } else if (nomNode.equals("family")) {
                    p.setFamilyName(text);
                } else if (nomNode.equals("dni")) {
                    p.setDni(text);
                } else if (nomNode.equals("streetAddressLine")) {
                    p.setAddress(text);
                } else if (nomNode.equals("city")) {
                    p.setCity(text);
                } else if (nomNode.equals("postalCode")) {
                    p.setPostalCode(text);
                } else if (nomNode.equals("country")) {
                    p.setCountry(text);
                }
            }

            if (mp != null) {
                if (nomNode.equals("code")) {
                    mp.setName(text);
                } else if (nomNode.equals("status")) {
                    mp.setStatus(text);
                } else if (nomNode.equals("medication")) {
                    medicament = text;
                } else if (nomNode.equals("dose")) {
                    Element dose = (Element) node;
                    dosi = dose.getAttribute("value") + " " + dose.getAttribute("unit");
                } else if (nomNode.equals("frequency")) {
                    frequencia = text;
                } else if (nomNode.equals("endDate")) {
                    tractamentAcabat = true;
                }
            }
            return;
        }

        // Element pare significa que creem un nou pacient
        if (nivell == 1) {
            p = new Pacient();
        }

        if (nomNode.equals("problem")) {
            mp = new MalaltiaPacient();
            mp.setTreatment("");
            mp.setDniPacient(p.getDni());  // la informació del pacient <recordTarget> apareix abans dels <problem>
        }

        // Cas recursiu: explorem els fills un nivell més avall
        NodeList fills = node.getChildNodes();
        for (int i = 0; i < fills.getLength(); i++) {
            recorrer(fills.item(i), nivell + 1,pacients,malPacients);
        }

        if (nomNode.equals("treatment") && mp != null) {
            if (!tractamentAcabat) {
                String tractament = medicament + " " + dosi + " " + frequencia;
                if (mp.getTreatment().isEmpty()) {
                    mp.setTreatment(tractament);
                } else {
                    mp.setTreatment(mp.getTreatment() + "; " + tractament);
                }
            }
            medicament = null;
            dosi = null;
            frequencia = null;
            tractamentAcabat = false;
        }

        if (nomNode.equals("problem")) {
            malPacients.add(mp);
            mp = null;
        }
        if (nivell == 1) {
            pacients.add(p);
            p = null;
        }
    }

    /**
     * Un element és fulla si no té cap fill de tipus element (només text, o res).
     * Atenció: un element buit també es considera fulla.
     */
    static boolean esFulla(Node node) {
        NodeList fills = node.getChildNodes();
        for (int i = 0; i < fills.getLength(); i++) {
            if (fills.item(i).getNodeType() == Node.ELEMENT_NODE) return false;
        }
        return true;
    }
}