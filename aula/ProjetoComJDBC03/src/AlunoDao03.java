import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlunoDao03 {
//Insert
	public void inserir(String nome, String cpf) {
		String sql = "INSERT INTO alunos (nome, cpf) VALUES (?,?)";
		try(Connection conn = Conexao.getConnection();
				PreparedStatement ecsqlp = conn.prepareStatement(sql)){
			ecsqlp.setString(1, nome);
			ecsqlp.setString(2, cpf);
			ecsqlp.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("Falha na inserção do aluno!");
		}
	}
	
	//Select
	public List<String> lista(){
		List<String> aluno = new ArrayList<>();
		String sql = "SELECT * FROM alunos";
		try(Connection conn = Conexao.getConnection();
				Statement ecsqls = conn.createStatement();
				ResultSet ardCon = ecsqls.executeQuery(sql)){
			while(ardCon.next()) {
				aluno.add(ardCon.getInt("id_alunos") + " - " + ardCon.getString("nome") + " - " + ardCon.getString("cpf"));
				}
			}catch(SQLException e) {
				e.printStackTrace();
				System.out.println("Falha ao consultar lista");
		}
				return aluno;
	}
	//DELETE
	public void delete(int id_aluno) {
		String sql = "DELETE FROM alunos WHERE id_alunos = ?";
		try(Connection conn = Conexao.getConnection();
				PreparedStatement ecsqlp = conn.prepareStatement(sql)){
			ecsqlp.setInt(1, id_aluno);
			ecsqlp.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("Falha ao deletar aluno! ");
		}
	}
	//UPDATE
	public void atualizar(String novoNome, String novoCpf, int id_aluno) {
		String sql = "UPDATE alunos set nome = ?, cpf = ? WHERE id_alunos = ?";
		try(Connection conn = Conexao.getConnection(); 
				PreparedStatement ecsqlp = conn.prepareStatement(sql)){
			ecsqlp.setString(1, novoNome);
			ecsqlp.setString(2, novoCpf);
			ecsqlp.setInt(3, id_aluno);
			ecsqlp.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("Falha na atualização do aluno!");
		}
	}

	
}
