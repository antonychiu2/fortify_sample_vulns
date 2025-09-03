import java.util.regex.Pattern;
import java.util.regex.Matcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

public class RegexInjectionDemo extends HttpServlet {

  public boolean badExample(javax.servlet.http.HttpServletRequest request) {
    // BAD: Unsanitized user input is used to construct a regular expression
    Pattern pattern = Pattern.compile(request.getParameter("regex"));
    Matcher matcher = pattern.matcher(request.getParameter("input"));

    return matcher.matches();
  }

  public boolean goodExample(javax.servlet.http.HttpServletRequest request) {
    // GOOD: User input is sanitized before constructing the regex
    Pattern pattern = Pattern.compile(Pattern.quote(request.getParameter("regex")));
    Matcher matcher = pattern.matcher(request.getParameter("input"));

    return matcher.matches();
  }

  public boolean badExamplePartOfStringConcat(javax.servlet.http.HttpServletRequest request) {
    Pattern pattern = Pattern.compile("\\w" + request.getParameter("regex") + "\\w");
    Matcher matcher = pattern.matcher(request.getParameter("input"));

    return matcher.find();
  }

  public boolean goodExamplePartOfStringConcat(javax.servlet.http.HttpServletRequest request) {
    Pattern pattern = Pattern.compile("\\w" + Pattern.quote(request.getParameter("regex")) + "\\w");
    Matcher matcher = pattern.matcher(request.getParameter("input"));

    return matcher.find();
  }

  public boolean badExampleNoVar(javax.servlet.http.HttpServletRequest request) {
    Matcher matcher = Pattern.compile(request.getParameter("regex")).matcher(request.getParameter("input"));

    return matcher.find(10);
  }

  public boolean goodExampleNoVar(javax.servlet.http.HttpServletRequest request) {
    Matcher matcher = Pattern.compile(Pattern.quote(request.getParameter("regex"))).matcher(request.getParameter("input"));

    return matcher.matches();
  }

  public boolean badExampleNoVarPartOfStringConcat(javax.servlet.http.HttpServletRequest request) {
    return Pattern.compile("\\w" + request.getParameter("regex") + "\\w")
                  .matcher(request.getParameter("input"))
                  .matches();
  }


  public boolean goodExampleNoVarPartOfStringConcat(javax.servlet.http.HttpServletRequest request) {
    return Pattern.compile("\\w" + Pattern.quote(request.getParameter("regex")) + "\\w")
                  .matcher(request.getParameter("input"))
                  .matches();
  }

  public boolean badExampleMultiInput(javax.servlet.http.HttpServletRequest request) {
    String regex = request.getParameter("regex");
    String regex2 = request.getParameter("regex2");

    return Pattern.compile("\\w" + regex + regex2 + "\\w")
                  .matcher(request.getParameter("input"))
                  .matches();
  }

  public boolean badExampleMultiInputSomeQuoted(javax.servlet.http.HttpServletRequest request) {
    String regex = request.getParameter("regex");
    String regex2 = Pattern.quote(request.getParameter("regex2"));

    return Pattern.compile("\\w" + regex + regex2 + "\\w")
                  .matcher(request.getParameter("input"))
                  .matches();
  }

  public boolean badExampleMultiInputNoVar(javax.servlet.http.HttpServletRequest request) {
    return Pattern.compile("\\w" + request.getParameter("regex") + request.getParameter("regex2") + "\\w")
                  .matcher(request.getParameter("input"))
                  .matches();
  }

  public boolean badExampleMultiInputNoVarSomeQuoted(javax.servlet.http.HttpServletRequest request) {
    return Pattern.compile("\\w" + Pattern.quote(request.getParameter("regex")) + request.getParameter("regex2") + "\\w")
                  .matcher(request.getParameter("input"))
                  .find();
  }
}
