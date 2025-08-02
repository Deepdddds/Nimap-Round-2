package io.project.demo.bo;

public class Response {

    

    private String message;

    private Object result;

   
    // Constructor for status and message only
    public Response(  String message) {
        
        this.message = message;
    }

    // Default constructor
    public Response() {
    }

 

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}

	 
	@Override
	public String toString() {
		return "Response [  message=" + message + ", result=" + result + ", listCount=]";
	}
    
    
}

