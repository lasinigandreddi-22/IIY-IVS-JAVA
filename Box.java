class Box
{
	double length;
	double width;
	double height;
	double volume (double l, double w, double h)
	{
          lenght = 1;
	  width = w;
	  heigth = h;
	double v =l*w*h;
 	return v;
	}
	
}
	Box()
	{
   	length = width = height = -1;
	}
	Box(double l, double w, double h)
	{
	  lenght = 1;
	  width = w;
	  heigth = h;
	}
class BoxDemo
{
  	public static void main(String[] args)
	{
	  Box b = new Box();
	  System.out.println(b.length);
          System.out.println(b.width);
	  System.out.println(b.height);
	  System.out.println(" volume : " + (b.length*b.width*b.height));
	 
	}
}
  