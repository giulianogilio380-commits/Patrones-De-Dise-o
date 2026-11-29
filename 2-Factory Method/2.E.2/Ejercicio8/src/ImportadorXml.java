import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public class ImportadorXml implements Importador {
    @Override
    public List<String> importar(String contenido) {
        if (contenido == null || contenido.isBlank()) {
            throw new IllegalArgumentException("El XML esta vacio.");
        }
        try {
            DocumentBuilderFactory fabrica = DocumentBuilderFactory.newInstance();
            fabrica.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            fabrica.setFeature("http://xml.org/sax/features/external-general-entities", false);
            fabrica.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            fabrica.setXIncludeAware(false);
            fabrica.setExpandEntityReferences(false);

            Document documento = fabrica.newDocumentBuilder()
                    .parse(new InputSource(new StringReader(contenido)));
            Node raiz = documento.getDocumentElement();
            NodeList hijos = raiz.getChildNodes();
            List<String> registros = new ArrayList<>();

            for (int i = 0; i < hijos.getLength(); i++) {
                Node nodo = hijos.item(i);
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    registros.add(nodo.getNodeName() + ": " + nodo.getTextContent().trim());
                }
            }
            return registros;
        } catch (Exception e) {
            throw new IllegalArgumentException("No se pudo leer el XML.", e);
        }
    }
}
