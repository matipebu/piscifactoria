package Rewards;

import Simulador.Simulador;
import SistemaRegistros.LogPisc;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class Crear {

    public static void addAlmacen(String botin) {
        try {
            int almacenados = 1;

            String rutaArchivo = "recompensas/almacen_" + botin.toLowerCase() + ".xml";
            if (existeArchivo(rutaArchivo)) {
                almacenados = obtenerValor(rutaArchivo);
                borrarArchivo(rutaArchivo);
                almacenados = almacenados + 1;
            }

            // Crear el documento XML
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            // Elemento raíz
            Element rootElement = document.createElement("reward");
            document.appendChild(rootElement);

            // Elementos hijos
            rootElement.appendChild(createElement(document, "name", "Almacén central [" + botin + "]"));
            rootElement.appendChild(createElement(document, "origin", "Ángel"));
            rootElement.appendChild(createElement(document, "desc", "Materiales para la construcción de un almacén central. Con la parte A, B, C y D, puedes obtenerlo de forma gratuita."));
            rootElement.appendChild(createElement(document, "rarity", "3"));

            Element giveElement = document.createElement("give");
            giveElement.appendChild(createElement(document, "building", "Almacén central", "code", "4"));
            giveElement.appendChild(createElement(document, "part", botin));
            giveElement.appendChild(createElement(document, "total", "ABCD"));
            rootElement.appendChild(giveElement);

            rootElement.appendChild(createElement(document, "quantity", String.valueOf(almacenados)));

            // Crear la carpeta si no existe
            File folder = new File("recompensas");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Crear el archivo XML en la carpeta "recompensas" con pretty-printing
            File file = new File(folder, "almacen_" + botin.toLowerCase() + ".xml");
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");  // Activar pretty-printing
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");  // Número de espacios por nivel

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo al crear recompensa almacen");
        }
    }

    public static void darComida(int botin) {
        try {
            int almacenados = 1;
            int cantidad = 0;

            cantidad = (botin == 1) ? 50 : cantidad;
            cantidad = (botin == 2) ? 100 : cantidad;
            cantidad = (botin == 3) ? 250 : cantidad;
            cantidad = (botin == 4) ? 500 : cantidad;
            cantidad = (botin == 5) ? 1000 : cantidad;

            String mostrar = String.valueOf(cantidad);

            String rutaArchivo = "recompensas/comida_" + botin + ".xml";
            if (existeArchivo(rutaArchivo)) {
                almacenados = obtenerValor(rutaArchivo);
                borrarArchivo(rutaArchivo);
                almacenados = almacenados + 1;
            }

            // Crear el documento XML
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            // Elemento raíz
            Element rootElement = document.createElement("reward");
            document.appendChild(rootElement);

            // Elementos hijos
            rootElement.appendChild(createElement(document, "name", "Comida general I"));
            rootElement.appendChild(createElement(document, "origin", "Ángel"));
            rootElement.appendChild(createElement(document, "desc", cantidad + " unidades de pienso multipropósito para todo tipo de peces."));
            rootElement.appendChild(createElement(document, "rarity", String.valueOf(botin - 1)));

            Element giveElement = document.createElement("give");
            giveElement.appendChild(createElement(document, "food", mostrar, "type", "general"));
            rootElement.appendChild(giveElement);

            rootElement.appendChild(createElement(document, "quantity", String.valueOf(almacenados)));

            // Crear la carpeta si no existe
            File folder = new File("recompensas");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Crear el archivo XML en la carpeta "recompensas" con pretty-printing
            File file = new File(folder, "comida_" + botin + ".xml");
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");  // Activar pretty-printing
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");  // Número de espacios por nivel

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo al crear recompensa comida");
        }
    }

    public static void darMonedas(int botin) {
        try {
            int almacenados = 1;
            int cantidad = 0;
            String romano = "";

            cantidad = (botin == 1) ? 100 : cantidad;
            cantidad = (botin == 2) ? 300 : cantidad;
            cantidad = (botin == 3) ? 500 : cantidad;
            cantidad = (botin == 4) ? 750 : cantidad;
            cantidad = (botin == 5) ? 1000 : cantidad;

            romano = (botin == 1) ? "I" : romano;
            romano = (botin == 2) ? "II" : romano;
            romano = (botin == 3) ? "III" : romano;
            romano = (botin == 4) ? "IV" : romano;
            romano = (botin == 5) ? "V" : romano;

            String rutaArchivo = "recompensas/monedas_" + botin + ".xml";
            if (existeArchivo(rutaArchivo)) {
                almacenados = obtenerValor(rutaArchivo);
                borrarArchivo(rutaArchivo);
                almacenados = almacenados + 1;
            }

            // Crear el documento XML
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            // Elemento raíz
            Element rootElement = document.createElement("reward");
            document.appendChild(rootElement);

            // Elementos hijos
            rootElement.appendChild(createElement(document, "name", "Monedas " + romano));
            rootElement.appendChild(createElement(document, "origin", "Ángel"));
            rootElement.appendChild(createElement(document, "desc", cantidad + " monedas"));
            rootElement.appendChild(createElement(document, "rarity", String.valueOf(botin - 1)));

            Element giveElement = document.createElement("give");
            giveElement.appendChild(createElement(document, "coins", String.valueOf(cantidad)));
            rootElement.appendChild(giveElement);

            rootElement.appendChild(createElement(document, "quantity", String.valueOf(almacenados)));

            // Crear la carpeta si no existe
            File folder = new File("recompensas");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Crear el archivo XML en la carpeta "recompensas" con pretty-printing
            File file = new File(folder, "monedas_" + botin + ".xml");
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");  // Activar pretty-printing
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");  // Número de espacios por nivel

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo al crear recompensa monedas");
        }
    }

    public static void addPisci(String botin, String tipoPisc) {
        try {
            int almacenados = 1;

            String tipo = "";
            int rareza = 0;
            int codigo = 0;

            tipo = (tipoPisc.equals("r")) ? "río" : tipo;
            tipo = (tipoPisc.equals("m")) ? "mar" : tipo;

            rareza = (tipoPisc.equals("r")) ? 3 : rareza;
            rareza = (tipoPisc.equals("m")) ? 4 : rareza;

            codigo = (tipoPisc.equals("r")) ? 1 : codigo;

            String rutaArchivo = "recompensas/pisci_" + tipoPisc + "_" + botin.toLowerCase() + ".xml";
            if (existeArchivo(rutaArchivo)) {
                almacenados = obtenerValor(rutaArchivo);
                borrarArchivo(rutaArchivo);
                almacenados = almacenados + 1;
            }

            // Crear el documento XML
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            // Elemento raíz
            Element rootElement = document.createElement("reward");
            document.appendChild(rootElement);

            // Elementos hijos
            rootElement.appendChild(createElement(document, "name", "Piscifactoría de mar [" + botin + "]"));
            rootElement.appendChild(createElement(document, "origin", "Ángel"));
            rootElement.appendChild(createElement(document, "desc", "Materiales para la construcción de una piscifactoría de " + tipo + ". Con la parte " + botin + " y B, puedes obtenerla de forma gratuita."));
            rootElement.appendChild(createElement(document, "rarity", String.valueOf(rareza)));

            Element giveElement = document.createElement("give");
            giveElement.appendChild(createElement(document, "building", "Piscifactoría de " + tipo, "code", String.valueOf(codigo)));
            giveElement.appendChild(createElement(document, "part", botin));
            giveElement.appendChild(createElement(document, "total", botin + "B"));
            rootElement.appendChild(giveElement);

            rootElement.appendChild(createElement(document, "quantity", String.valueOf(almacenados)));

            // Crear la carpeta si no existe
            File folder = new File("recompensas");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Crear el archivo XML en la carpeta "recompensas" con pretty-printing
            File file = new File(folder, "pisci_" + tipoPisc + "_" + botin.toLowerCase() + ".xml");
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");  // Activar pretty-printing
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");  // Número de espacios por nivel

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo al recompensa piscifactoria");
        }
    }

    public static void addTanque(String tipo_pisc) {
        try {
            int almacenados = 1;
            String tipo = "";
            int rareza = 0;
            int codigo = 0;

            tipo = (tipo_pisc.equals("r")) ? "río" : tipo;
            tipo = (tipo_pisc.equals("m")) ? "mar" : tipo;

            rareza = (tipo_pisc.equals("r")) ? 2 : rareza;
            rareza = (tipo_pisc.equals("m")) ? 3 : rareza;

            codigo = (tipo_pisc.equals("r")) ? 2 : codigo;
            codigo = (tipo_pisc.equals("m")) ? 3 : codigo;

            String rutaArchivo = "recompensas/tanque_" + tipo_pisc + ".xml";
            if (existeArchivo(rutaArchivo)) {
                almacenados = obtenerValor(rutaArchivo);
                borrarArchivo(rutaArchivo);
                almacenados = almacenados + 1;
            }

            // Crear el documento XML
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            // Elemento raíz
            Element rootElement = document.createElement("reward");
            document.appendChild(rootElement);

            // Elementos hijos
            rootElement.appendChild(createElement(document, "name", "Tanque de " + tipo));
            rootElement.appendChild(createElement(document, "origin", "Ángel"));
            rootElement.appendChild(createElement(document, "desc", "Materiales para la construcción, de forma gratuita, de un tanque de una piscifactoría de " + tipo + "."));
            rootElement.appendChild(createElement(document, "rarity", String.valueOf(rareza)));

            Element giveElement = document.createElement("give");
            giveElement.appendChild(createElement(document, "building", "Tanque de " + tipo, "code", String.valueOf(codigo)));
            giveElement.appendChild(createElement(document, "part", "A"));
            giveElement.appendChild(createElement(document, "total", "A"));
            rootElement.appendChild(giveElement);

            rootElement.appendChild(createElement(document, "quantity", String.valueOf(almacenados)));

            // Crear la carpeta si no existe
            File folder = new File("recompensas");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Crear el archivo XML en la carpeta "recompensas" con pretty-printing
            File file = new File(folder, "tanque_" + tipo_pisc + ".xml");
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");  // Activar pretty-printing
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");  // Número de espacios por nivel

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo al crear recompensa tanque");
        }
    }

    private static Element createElement(Document document, String tagName, String textContent, String... attributes) {
        Element element = document.createElement(tagName);
        element.setTextContent(textContent);

        for (int i = 0; i < attributes.length; i += 2) {
            element.setAttribute(attributes[i], attributes[i + 1]);
        }

        return element;
    }

    private static boolean existeArchivo(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        return archivo.exists();
    }

    private static void borrarArchivo(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        archivo.delete();
    }

    public static int obtenerValor(String rutaArchivo) {
        try {
            File archivoXML = new File(rutaArchivo);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(archivoXML);

            // Obtener el valor de quantity
            NodeList nodeList = doc.getElementsByTagName("quantity");
            if (nodeList.getLength() > 0) {
                Element quantityElement = (Element) nodeList.item(0);
                String quantityValue = quantityElement.getTextContent();
                return Integer.parseInt(quantityValue);
            }
        } catch (Exception e) {
            Simulador.logPisc.escribirEnArchivoErrores("Fallo  de recompensa");
        }

        return 1; // Valor predeterminado si hay un error
    }
}
