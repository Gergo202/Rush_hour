package hu.nye.progtech;

import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GameStateStore {
    /*public void save (Board board, String currentPlayer, Path file) throws Exception {
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }

        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();

        Element root = document.createElement("game");
        root.setAttribute("rows", String.valueOf(board.getRows()));
        root.setAttribute("columns", String.valueOf(board.getColumns()));
        root.setAttribute("currentPlayer", currentPlayer);
        document.appendChild(root);

        for (Vehicle vehicle : board.getVehicles()) {
            Element e = document.createElement("vehicle");

            e.setAttribute("id", vehicle.id);
            e.setAttribute("row", String.valueOf(vehicle.row));
            e.setAttribute("column", String.valueOf(vehicle.column));
            e.setAttribute("length", String.valueOf(vehicle.length));
            e.setAttribute("horizontal", String.valueOf(vehicle.horizontal));
            e.setAttribute("owner", String.valueOf(vehicle.owner));
            root.appendChild(e);
        }

        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.transform(new DOMSource(document), new StreamResult(file.toFile()));
    }

    public LoadedGame load(Path file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(file.toFile());

        Element root = document.getDocumentElement();

        String currentPlayer = root.getAttribute("currentPlayer");

        if (!currentPlayer.equals("A") && !currentPlayer.equals("B")) {
            throw new IllegalArgumentException("Hibás vagy hiányzó aktuális játékos!\n");
        }

        List<Vehicle> vehicles = new ArrayList<>();
        NodeList nodes = root.getElementsByTagName("vehicle");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element e = (Element) nodes.item(i);
            Vehicle vehicle = new Vehicle(e.getAttribute("id"), Integer.parseInt(e.getAttribute("row")),
                    Integer.parseInt(e.getAttribute("column")), Integer.parseInt(e.getAttribute("length")),
                    Boolean.parseBoolean(e.getAttribute("horizontal")), e.getAttribute("owner"));

            vehicle.exited = Boolean.parseBoolean(e.getAttribute("exited"));
            vehicles.add(vehicle);
        }
        Vehicle[] vehicleArray = vehicles.toArray(new Vehicle[0]);
        Board board = new Board(vehicleArray);

        return new LoadedGame(board, currentPlayer);
    }

    public record LoadedGame (Board board, String currentPlayer) {}*/
}
