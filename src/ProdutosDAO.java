import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {
    private Connection conn;

    public ProdutosDAO() {
        this.conn = ConexaoDB.conectar();
    }

    // ======================================================================
    // MÉTODOS EXISTENTES (ATIVIDADE 2)
    // ======================================================================

    public void cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, "Disponível");
            prep.executeUpdate();

            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + e.getMessage());
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos";

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }

            return listagem;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao carregar a listagem de produtos: " + e.getMessage());
            return listagem;
        }
    }

    // ======================================================================
    // NOVOS MÉTODOS - ATIVIDADE 3
    // ======================================================================

    /**
     * Atualiza o status de um produto para "Vendido"
     * @param id ID do produto a ser vendido
     */
    public void venderProduto(int id) {
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            prep.setInt(1, id);
            prep.executeUpdate();

            JOptionPane.showMessageDialog(null, 
                "Produto vendido com sucesso!");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao vender produto: " + e.getMessage());
        }
    }

    /**
     * Lista todos os produtos com status "Vendido"
     * @return ArrayList com os produtos vendidos
     */
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido'";

        try {
            PreparedStatement prep = conn.prepareStatement(sql);
            ResultSet resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }

            return listagem;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao listar produtos vendidos: " + e.getMessage());
            return listagem;
        }
    }
}
