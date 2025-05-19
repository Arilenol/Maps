package app;
public class Ville2D {
		Integer id;
		private double x;
		private double y;

		public Ville2D(Integer name, double x, double y) {
			this.id = name;
			this.x = x;
			this.y = y;
		}

		public Integer getid() {
			return id;
		}

		public void setid(Integer name) {
			this.id = name;
		}

		public double getX() {
			return x;
		}

		public void setX(double x) {
			this.x = x;
		}

		public double getY() {
			return y;
		}

		public void setY(double y) {
			this.y = y;
		}

		@Override
		public String toString() {
			return "Ville = " + id + ", x=" + x + ", y=" + y ;
		}
		

	}