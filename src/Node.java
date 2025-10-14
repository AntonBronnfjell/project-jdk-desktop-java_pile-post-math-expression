
public class Node 
{
	private String Data;
	private Node Next; 
	public Node(String Data, Node Next)
	{
		this.Data = Data;
		this.Next = Next;
	}
	public String getData()
	{
		return Data;
	}
	public void setData(String Data)
	{
		this.Data = Data;
	}
	public Node getNext()
	{
		return Next;
	}
	public void setNext(Node Next)
	{
		this.Next = Next;
	}
}
