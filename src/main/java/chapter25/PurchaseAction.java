package chapter25;

import java.util.List;

import bean.Item;
import dao.PurchaseDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class PurchaseAction extends Action {
	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		// セクション属性を取得
		HttpSession session=request.getSession();
		// リクエストパラメータ（ユーザーが入力した名前と住所）を受け取る
		String name=request.getParameter("name");
		String address=request.getParameter("address");
		// 名前もしくは住所が空だった場合はエラーページ遷移させる
		if (name.isEmpty() || address.isEmpty()) {
			return "purchase-error-empty.jsp";
		}
		// PurchaseDAOクラスを実体化する
		PurchaseDAO dao=new PurchaseDAO();
		// セクション属性からカート情報を取得する
		List<Item> cart=(List<Item>)session.getAttribute("cart");
		// カート情報が空もしくはDBへのinsertが失敗した場合
		// エラーページへ遷移させる
		if (cart==null || !dao.insert(cart, name, address)) {
			return "purchase-error-insert.jsp";
		}
		// DBへのinsertが成功したら
		
		// セッション属性のカート情報を削除する前に JSP に渡す
		request.setAttribute("name", name);
		request.setAttribute("address", address);
		request.setAttribute("cart", cart);

		// セクション属性のカート情報を削除する
		session.removeAttribute("cart");
		// 「購入手続きが完了しました」ページに遷移する
		return "purchase-out.jsp";
	}
}
