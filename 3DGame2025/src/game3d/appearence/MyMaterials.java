	package game3d.appearence;
	
	import javax.media.j3d.Material;
	
	public class MyMaterials extends Material {
		public final static int BRASS = 0;
		public final static int BRONZE = 1;
		public final static int WOOD = 2;
		public final static int CLOTH = 3;
		public final static int PINE_LEAVES = 4;
		public final static int PAPER = 5;
		public final static int BRICK = 6;
	
		public MyMaterials(int type) {
			switch (type) {
			case BRASS:
				this.setAmbientColor(0.329412f, 0.223529f, 0.027451f);
				this.setDiffuseColor(0.790392f, 0.568627f, 0.113725f);
				this.setSpecularColor(0.992157f, 0.941176f, 0.807843f);
				this.setShininess(27.8974f);
				break;
			case BRONZE:
				this.setAmbientColor(0.2125f, 0.1275f, 0.054f);
				this.setDiffuseColor(0.714f, 0.4284f, 0.18144f);
				this.setSpecularColor(0.393548f, 0.271906f, 0.166721f);
				this.setShininess(25.6f);
				break;
			case WOOD:
				this.setAmbientColor(0.21f, 0.12f, 0.05f);
				this.setDiffuseColor(0.55f, 0.35f, 0.20f);
				this.setSpecularColor(0.10f, 0.10f, 0.10f);
				this.setShininess(10.0f);
				break;
			case CLOTH:
				this.setAmbientColor(0.1f, 0.1f, 0.1f);
				this.setDiffuseColor(0.6f, 0.6f, 0.6f);
				this.setSpecularColor(0.01f, 0.01f, 0.01f);
				this.setShininess(2.0f);
				break;
			case PINE_LEAVES:
				this.setAmbientColor(0.05f, 0.15f, 0.05f);
				this.setDiffuseColor(0.1f, 0.35f, 0.1f);
				this.setSpecularColor(0.05f, 0.05f, 0.05f);
				this.setShininess(10.0f);
				break;
			case PAPER:
				this.setAmbientColor(0.2f, 0.2f, 0.2f);
				this.setDiffuseColor(0.9f, 0.9f, 0.9f);
				this.setSpecularColor(0.0f, 0.0f, 0.0f);
				this.setShininess(1.0f);
				break;
			case BRICK:
	            this.setAmbientColor(0.3f, 0.1f, 0.05f);
	            this.setDiffuseColor(0.7f, 0.3f, 0.1f); 
	            this.setSpecularColor(0.05f, 0.05f, 0.05f);
	            this.setShininess(5.0f);
	            break;
			}
		}
	}