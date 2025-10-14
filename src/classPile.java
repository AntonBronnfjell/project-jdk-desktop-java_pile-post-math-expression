
public class classPile {
	
	private Node Root;
	private int Size;
	public classPile() {
		Root = null;
		Size = 0;
	}
	
	public void Push(String Value) {
		Node auxiliarNode = new Node(Value, null);
        if (Root == null)
        {
            Root = auxiliarNode;
        }
        else
        {
            auxiliarNode.setNext(Root);
            Root = auxiliarNode;
        }
        Size++;
	}
	
	public String Pop() {
		if(Root == null) {
			return null;
		}
		else {
			String Value = Root.getData();
			Root = Root.getNext();
			Size--;
			return Value;
		}
	}

	public String Peek() {
		return (Root == null) ? null : Root.getData();
	}
	
	public String getRoot() {
		int Index = 0;
		classPost classPost = new classPost();
		String[] Expression = new String[Size()];
		String invertedExpression = "";
		Node auxiliarNode = Root;
		do {
			Expression[Index] = auxiliarNode.getData();
			auxiliarNode = auxiliarNode.getNext();
			Index++;
		}
		while (auxiliarNode.getNext() != null);
		for (int i = Expression.length - 1; i >= 0; i--) {
			invertedExpression += Expression[i];
		}
		return classPost.Debug((invertedExpression)).replace("()", "");
	}
	
	public boolean isEmpty() {
		return (Size == 0);
	}
	
	public int Size() {
		return Size;
	}
	
	public void setRoot(Node Root) {
		this.Root = Root;
	}
}
