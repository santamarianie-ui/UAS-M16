import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TargetDAO {

    public void simpanTarget(Target t) {

        try {

            Connection conn = DatabaseKoneksi.getConnection();

            String sql = "INSERT INTO bounty_list(nama_target,harga_bounty) VALUES (?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, t.getNamaTarget());
            ps.setInt(2, t.getHargaBounty());

            ps.executeUpdate();

            SecurityLogger.getInstance().catatLog(
                    "Tambah Target : " + t.getNamaTarget());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ArrayList<Target> getAllTarget() {

        ArrayList<Target> list = new ArrayList<>();

        try {

            Connection conn = DatabaseKoneksi.getConnection();

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM bounty_list");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Target t = new Target();

                t.setId(rs.getInt("id"));
                t.setNamaTarget(rs.getString("nama_target"));
                t.setHargaBounty(rs.getInt("harga_bounty"));

                list.add(t);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

}