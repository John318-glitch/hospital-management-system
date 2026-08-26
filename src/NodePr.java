
public class NodePr <t>{
	 t data;
	NodePr <t> next;
	int priority;	
	

		
		public NodePr(t a,int b){
			data=a;
			next=null;
			priority=b;
		}
		public NodePr(t a){
			data=a;
			next=null;
			priority=0;
		}	
}
