Java EE (Enterprise Edition) | Jakarata EE
Version - 1.8 
 - Java EE
 Oracle/Sun

Jakarta EE (9/10/11) 
 - Eclipse Foundation
What is it ?
- Specifications(API) for developing server side , transactional , multi threaded , scalable , enterprise(corporate) level app.
Eg - Servlet , JSP(Java Server Page), JPA(Java Persistence API) , Connection Pooling , JSTL(JSP standard tag lib) , JMS (Java Messaging Service), Web Services(SOAP | REST)......
Why ?
1. Can support different type of clients (thin | thick | smart)
2. Server independence
3. Java EE servers(web server | application server) supply ready made implementation of Java EE specifcations , so that web developers can focus on B.L (business logic)


Web browser 
-URL : uniform resource locator 
http://localhost:8080/day1.1/
http : scheme | protocol (Application layer protocol)
localhost - DNS qualified host name | IP address  - Network layer (Resolved by IP layer)
8080 - default TCP listener port - resolved by transmission control protocol (reliable , feed back based)
/day1.1/ - path (URI)
In Java web app - URI starts with context path(eg /day1.1)

Enter Servlets
What is it ?
 - java class 
 - without main method
 - dynamic web component 
 - whose life cycle (init , service , destroy) is managed by WC
1. init - WC invokes init method , in the beginning of servlet life cycle
- once
- By default - lazily 
 - After client sends the 1st request to the servlet.
 Can be changed to eager (i.e right after app start up)
Eg - DAO instance

2. destroy
 - WC invokes it
 - end of life cycle (just before GC - garbage collection)
 - Triggers
server shut down | re load application | un load (un deploy) application
Eg - DAO clean up 

3. service
- WC invokes it
- per every request
Eg - DAO's CRUD methods

Why ?
To perform Jobs
 - request processing
 - B.L (business logic)
 - manage DAL | DAO 
 - page navigation
 - response generation

Servlet API 
1. jakarta.servlet.Servlet
- Root interface (starting point)
Methods 
1. public void init(ServletConfig config) throws ServletException
- ServletException is raised in case init failure
- checked exception

2. public void service(ServletRequest rq,ServletResponse rs) throws ServletException
,IOException

jakarta.servlet.ServletRequest 
- i/f (interface) 
- represents HTTP request 
jakarata.servlet.ServletResponse
 - i/f
- represents HTTP response.

3. public void destroy() 

2. Servlet i/f is implemented by
jakarta.servlet.GenericServlet
 - abstract class
 - init & destroy : concrete
 - service : abstract

Do not extend from GenericServlet
 - since it doesn't directly support HTTP features

3. Extended by jakarta.servlet.http.HttpServlet
- abstract class
- no abstract methods !
It implements service method
-> Acts like dispatcher
If HTTP method GET -> it calls doGet
If HTTP method POST -> it calls doPost
If HTTP method PUT -> it calls doPut
If HTTP method DELETE -> it calls doDelete
......
Dev Steps for creating a servlet

1. Create Java class - extends HttpServlet
2. To Handle , GET
- override doGet method
protected void doGet(HttpServletRequest rq, HttpServletResponse rs) throws ServletException , IOException

HttpServletRequest - extends ServletRequest
HttpServletResponse - extends ServletResponse

What will happen if you don't override any of doXXX methods
- SC 405 => method not implemented !

2.1 Set response content type
Method of ServletResponse
public void setContentType(String contType); //text/html
2.2 To send text response 
Method of ServletResponse
public PrintWriter getWriter() throws IOException
OR
To send bin response 
Method of ServletResponse
public ServletOutputStream getOutputStream() throws IOException

2.3 Add dynamic resp to resp buffer.
Methods of PrintWriter
 - print | println | printf | write

2.4 Close PrintWriter 
- resp is sent to the clnt.

How to deploy a servlet with WC ?
1. Legacy option
- Using XML tags (in web.xml)
OR
2. Modern approach
- use annotation 
@WebServlet("/url-pattern") //Eg. /hello
public class HelloWorldServlet extends HttpServlet {....}
Meaning
- WC creates an empty Map (HashMap) @ application start up.
- WC uses reflection to read servlet classes & populates request map

Key  - url pattern
Value - Fully qualified servlet class name

Eg . Web browser sends request
URL - http://host:port/day1.1/hello
/day1.1/hello - path
/hello - URL Pattern
 

To change servlet init sequence from Lazy (default) -> Eager
=> WC will start the servlet life cycle 
 -at app start up































