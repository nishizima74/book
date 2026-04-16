package tool;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// *あらゆる文字列が対象になる
@WebServlet(urlPatterns={"*.action"})
public class FrontController extends HttpServlet {

	public void doPost(
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		try {
			// Search.action をURLから切り取る
			String path=request.getServletPath().substring(1);
			// Search.action を SearchAction に置き換える
			String name=path.replace(".a", "A").replace('/', '.');
			// SearchAction.javaを実行するための準備
			Action action=(Action)Class.forName(name).
				getDeclaredConstructor().newInstance();
			String url=action.execute(request, response);
			// SearchAction.javaを実行する
			request.getRequestDispatcher(url).
				forward(request, response);
		} catch (Exception e) {
			e.printStackTrace(out);
		}
	}

	public void doGet(
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		doPost(request, response);
	}
}
