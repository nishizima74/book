package chapter25;

import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ProductAction extends Action {
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		// セッション属性を取得
		HttpSession session=request.getSession();
		// ユーザーが入力した検索キーワードを取得する
		String keyword=request.getParameter("keyword");
		if (keyword==null) keyword="";

		// ProductDaoクラスを実体化する
		ProductDAO dao=new ProductDAO();
		// daoオブジェクトのsearchメソッドを呼び出し
		// DBから取得したデータをlistオブジェクトに格納する
		List<Product> list=dao.search(keyword);
		// セッション属性にlistオブジェクトを格納する
		session.setAttribute("list", list);
		// product.jspにフォワードする
		return "product.jsp";
	}
}
