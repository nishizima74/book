package chapter25;

import java.util.ArrayList;
import java.util.List;

import bean.Item;
import bean.Product;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartAddAction extends Action {

	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		// セッション属性を取得
		HttpSession session=request.getSession();

		// product.jspから渡されたリクエストパラメータを取得
		int id=Integer.parseInt(request.getParameter("id"));
		
		// セッション属性からカート情報を取得する
		List<Item> cart=(List<Item>)session.getAttribute("cart");
		// カート情報が空の場合
		if (cart==null) {
			// 新規にカートのリストを作成
			cart=new ArrayList<Item>();
			// カートのリストをセッション属性に保存する
			session.setAttribute("cart", cart);
		}

		// カート内にある商品の個数を1つ増やす
		for (Item i : cart) {
			if (i.getProduct().getId()==id) {
				i.setCount(i.getCount()+1);
				return "cart.jsp";
			}
		}

		// カート内にない商品を追加する
		List<Product> list=(List<Product>)session.getAttribute("list");
		for (Product p : list) {
			if (p.getId()==id) {
				Item i=new Item();
				i.setProduct(p);
				i.setCount(1);
				cart.add(i);
			}
		}
		return "cart.jsp";
	}
}
