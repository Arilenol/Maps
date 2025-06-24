package fr.sae.app;
public class Ville2D extends AbstractVille {
		Integer id;
		private double x;
		private double y;

		public Ville2D(Integer id, double x, double y) {
			super(id);
			this.x = x;
			this.y = y;
		}

		public void setIdBis(Integer name) {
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
			return "ville : " + super.toString() + " {"+this.x+";"+this.y+ "}";
		}	
		

	}