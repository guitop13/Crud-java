import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FuncionarioDAO{
    public void inserir(String nome, double salario){
        String sql = "INSERT INTO funcionario (nome, salario) VALUES(?,?)";
        try {
            Connection conn = Conexao.conecta();

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,nome);
            ps.setDouble(2,salario);

            ps.executeUpdate();

            System.out.println("inserido com sucesso");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void select (){
        String sql ="SELECT * FROM funcionario";
        try{
            Connection conn = Conexao.conecta();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                String nome = rs.getString("nome");
                double salario = rs.getDouble("salario");

                System.out.println(nome + "-" + salario);
            }
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void atualizarSelect(String nome, double salario){
        String sql = "UPDATE funcionario SET salario = ? where nome = ?";

        try{

            Connection conn = Conexao.conecta();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, salario);
            ps.setString(2,nome);

            ps.executeUpdate();

            System.out.println("Atualizado com sucesso");

            conn.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void deletarname(String nome){
        String sql = "DELETE FROM funcionario WHERE nome = ?";

        try {
            Connection conn = Conexao.conecta();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,nome);

            ps.executeUpdate();
            System.out.println("Funcionario deletado");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}