package util;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;       
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;

public class XMLReader {
	
	private static Document doc;

    public XMLReader(String xmlFilePath) {
        try {
            doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(xmlFilePath);
            doc.getDocumentElement().normalize();
        } catch (Exception e) {
            throw new RuntimeException("Unable to load XML: " + xmlFilePath);
        }
    }

    public String getLocator(String elementName) {
        NodeList nodeList = doc.getElementsByTagName("Element");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                String name = element.getElementsByTagName("NameOfElement").item(0).getTextContent();

                if (name.equals(elementName)) {
                    return element.getElementsByTagName("Value").item(0).getTextContent();
                }
            }
        }
        throw new RuntimeException("Element not found in XML: " + elementName);
    }

}
