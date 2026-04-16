package chapter25;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartClearAction extends Action {
    @SuppressWarnings("unchecked")
    public String execute(
        HttpServletRequest request, HttpServletResponse response
    ) throws Exception {

        HttpSession session = request.getSession();

        // cart を空にする
        session.setAttribute("cart", new java.util.ArrayList<>());

        return "cart.jsp";
    }
}