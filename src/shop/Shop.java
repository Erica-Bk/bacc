package shop;

import java.math.BigDecimal;
import java.sql.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;

import backoffice.*;
import tools.*;

public class Shop {

    public User findUserByEmailAndPassword(String email, String password) throws MonException {
        Database db = new Database();
        Connection c = null;
        User user = null;

        try {
            c = db.dbconnect();

            String requete = "SELECT * FROM USER_BACKOFFICE WHERE email = ? AND password = ?";

            PreparedStatement ps = c.prepareStatement(requete);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            boolean found = false;
            if (rs.next()) {
                found = true;
                user = new User();
                user.setId(Integer.parseInt(rs.getString("id_user")));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setBirthdate(rs.getDate("birthdate").toLocalDate());
            }
            if (!found) {
                throw new MonException("Nom d'utilisateur ou mot de passe incorrect.");
            }

            rs.close();
            ps.close();
            c.close();

        } catch (SQLException e) {
            throw new MonException("⚠️ Erreur SQL (login) : " + e.getMessage());
        }

        return user;
    }

    public boolean usernameExists(String username) throws MonException {
        Database db = new Database();
        Connection c = null;
        boolean exists = false;

        try {
            c = db.dbconnect();

            String requete = "SELECT COUNT(*) AS NB FROM USER_APP WHERE USERNAME = ?";
            PreparedStatement ps = c.prepareStatement(requete);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = rs.getInt("NB") > 0;
            }

            rs.close();
            ps.close();
            c.close();

        } catch (SQLException e) {
            throw new MonException("Erreur SQL lors de la vérification du nom d'utilisateur");
        }

        return exists;
    }

    public void createUser(User client) throws MonException {
        Database db = new Database();
        Connection c = null;

        try {
            c = db.dbconnect();

            if (usernameExists(client.getName())) {
                throw new MonException("Ce nom d'utilisateur est déjà utilisé.");
            }

            String sqlSeq = "SELECT SEQ_UTILISATEUR.NEXTVAL AS VAL FROM DUAL";
            PreparedStatement psSeq = c.prepareStatement(sqlSeq);
            ResultSet rsSeq = psSeq.executeQuery();
            rsSeq.next();

            int val = rsSeq.getInt("VAL");

            rsSeq.close();
            psSeq.close();

            String generatedId = "U" + String.format("%05d", val);

            String sqlUser =
                "INSERT INTO user (name, email, password, birthdate) " +
                "VALUES (?, ?, ?, ?)";

            PreparedStatement psUser = c.prepareStatement(sqlUser);
            psUser.setString(1, client.getName());
            psUser.setString(2, client.getEmail());
            psUser.setString(3, client.getPassword());
            psUser.setDate(4, java.sql.Date.valueOf(client.getBirthdate()));

            psUser.executeUpdate();
            psUser.close();

            c.commit();
            c.close();

        } catch (SQLException e) {
            throw new MonException("Erreur SQL lors de la création de l'utilisateur");
        }
    }

    public Category[] getAllCategories() throws Exception {
        ArrayList<Category> list = new ArrayList<>();

        String sql = "SELECT id_category, designation FROM category ORDER BY designation";

        try (Connection c = new Database().dbconnect();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category cat = new Category(
                        rs.getInt("id_category"),
                        rs.getString("designation")
                );
                list.add(cat);
            }
        }

        return list.toArray(new Category[0]);
    }

    // 🏷️ Récupérer toutes les marques
    public Brand[] getAllBrands() throws Exception {
        ArrayList<Brand> list = new ArrayList<>();

        String sql = "SELECT id_brand, designation FROM brand ORDER BY designation";

        try (Connection c = new Database().dbconnect();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Brand b = new Brand(
                        rs.getInt("id_brand"),
                        rs.getString("designation")
                );
                list.add(b);
            }
        }

        return list.toArray(new Brand[0]);
    }

    public Color[] getAllColors() throws Exception {

        ArrayList<Color> list = new ArrayList<>();

        String sql = "SELECT id_color, designation FROM color ORDER BY designation";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Color col = new Color(
                        rs.getInt("id_color"),
                        rs.getString("designation")
                );
                list.add(col);
            }
        }

        return list.toArray(new Color[0]);
    }

    public Item[] getAllItems() throws Exception {

        ArrayList<Item> list = new ArrayList<>();

        String sql = "SELECT id_item, category, name, photo, description, price, brand, put_to_sale_date, couleur " +
                    "FROM item ORDER BY id_item DESC";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Item it = new Item(
                    rs.getInt("id_item"),
                    rs.getInt("category"),
                    rs.getString("name"),
                    rs.getString("photo"),
                    rs.getString("description"),
                    rs.getInt("price"),
                    rs.getInt("brand"),
                    LocalDate.parse(rs.getString("put_to_sale_date")),
                    rs.getInt("couleur") 
                );
                list.add(it);
            }
        }

        return list.toArray(new Item[0]);
    }

    public Item getItemByID(int id) throws Exception {

        String sql = "SELECT id_item, category, name, photo, description, price, brand, put_to_sale_date, couleur " +
                    "FROM item WHERE id_item = ?";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Item(
                            rs.getInt("id_item"),
                            rs.getInt("category"),
                            rs.getString("name"),
                            rs.getString("photo"),
                            rs.getString("description"),
                            rs.getInt("price"),
                            rs.getInt("brand"),
                            LocalDate.parse(rs.getString("put_to_sale_date")),
                            rs.getInt("couleur") 
                    );
                }
            }
        }

        return null; // pas trouvé
    }

    public void insertClient(Client cl) throws Exception {

        String sql = "INSERT INTO client (email, name, forename, birthday, password, record_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, cl.getEmail());
            ps.setString(2, cl.getName());
            ps.setString(3, cl.getForename());
            ps.setDate(4, cl.getBirthday());
            ps.setString(5, cl.getPassword());
            ps.setDate(6, cl.getRecordDate());

            ps.executeUpdate();
        }
    }

    public Client findClientByEmailAndPassword(String email, String password) throws Exception {

        String sql = "SELECT id_client, email, name, forename, birthday, password, record_date " +
                    "FROM client WHERE email = ? AND password = ?";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Client(
                            rs.getInt("id_client"),
                            rs.getString("email"),
                            rs.getString("name"),
                            rs.getString("forename"),
                            rs.getDate("birthday"),
                            rs.getString("password"),
                            rs.getDate("record_date")
                    );
                }
            }
        }

        return null;
    }

    public void insertCart(int idClient, Item item, int qty) throws Exception {

        String sql = "INSERT INTO cart (id_item, id_client, quantite, price_total, statut) VALUES (?, ?, ?, ?, 0)";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, item.getIdItem());
            ps.setInt(2, idClient);
            ps.setInt(3, qty);

            BigDecimal total = BigDecimal.valueOf(item.getPrice())
                                        .multiply(BigDecimal.valueOf(qty));

            ps.setBigDecimal(4, total);

            ps.executeUpdate();
        }
    }

    public Cart[] getCartOpenByClient(int idClient) throws Exception {

        ArrayList<Cart> list = new ArrayList<>();

        String sql =
            "SELECT c.id_cart, c.id_item, c.id_client, c.quantite, c.price_total, c.statut, " +
            "       i.name AS item_name, i.photo AS item_photo, i.price AS item_price " +
            "FROM cart c " +
            "JOIN item i ON i.id_item = c.id_item " +
            "WHERE c.id_client = ? AND c.statut = 0 " +
            "ORDER BY c.id_cart ASC";

        try (Connection cn = new Database().dbconnect();
            PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idClient);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cart cart = new Cart(
                            rs.getInt("id_cart"),
                            rs.getInt("id_item"),
                            rs.getInt("id_client"),
                            rs.getInt("quantite"),
                            rs.getBigDecimal("price_total"),
                            rs.getInt("statut"),
                            rs.getString("item_name"),
                            rs.getString("item_photo"),
                            rs.getInt("item_price")
                    );
                    list.add(cart);
                }
            }
        }

        return list.toArray(new Cart[0]);
    }

    public Integer getOpenCartId(int idClient, int idItem) throws Exception {
        String sql = "SELECT id_cart FROM cart WHERE id_client = ? AND id_item = ? AND statut = 0";
        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idClient);
            ps.setInt(2, idItem);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("id_cart");
            }
        }
        return null;
    }

    public void updateCartQtyAndTotal(int idCart, int qty, java.math.BigDecimal total) throws Exception {
        String sql = "UPDATE cart SET quantite = ?, price_total = ? WHERE id_cart = ?";
        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setBigDecimal(2, total);
            ps.setInt(3, idCart);
            ps.executeUpdate();
        }
    }

    public Remise getRemiseByType(String type) throws Exception {

        String sql = "SELECT id_remise, minimum_achat, reduction, type_remise " +
                    "FROM remise WHERE type_remise = ?";

        try (Connection c = new Database().dbconnect();
            PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, type);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Remise(
                            rs.getInt("id_remise"),
                            rs.getInt("minimum_achat"),
                            rs.getInt("reduction"),
                            rs.getString("type_remise").trim()
                    );
                }
            }
        }
        return null;
    }

    public void upsertRemise(String type, int minimumAchat, int reduction) throws Exception {

        Remise r = getRemiseByType(type);

        if (r == null) {
            String sql = "INSERT INTO remise (minimum_achat, reduction, type_remise) VALUES (?, ?, ?)";
            try (Connection c = new Database().dbconnect();
                PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, minimumAchat);
                ps.setInt(2, reduction);
                ps.setString(3, type);
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE remise SET minimum_achat = ?, reduction = ? WHERE id_remise = ?";
            try (Connection c = new Database().dbconnect();
                PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, minimumAchat);
                ps.setInt(2, reduction);
                ps.setInt(3, r.getIdRemise());
                ps.executeUpdate();
            }
        }
    }

    public static String formatMoney(Number value) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return df.format(value) + " Ar";
    }

}
