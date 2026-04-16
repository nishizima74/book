package chapter25;

import java.util.List;

import bean.Item;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class PreviewAction extends Action {
	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		// セッション属性を取得する
		HttpSession session=request.getSession();

		// セッション属性の中にキーワードcustomerに関するデータが
		// あるかどうかを調べる
		if (session.getAttribute("customer")==null) {
			// 上記データがなかった場合はログインページに遷移させる
			return "preview-error-login.jsp";
		}
		// ログインしている場合、セッション属性からカート情報を取得する
		List<Item> cart=(List<Item>)session.getAttribute("cart");
		// カートの中身が空の場合
		if (cart==null || cart.size()==0) {
			// 「カートに商品がありません」ページに遷移させる
			return "preview-error-cart.jsp";
		}
		//カートの中身が空でない場合
		//購入ページへ遷移させる
		return "purchase-in.jsp";
	}
}
