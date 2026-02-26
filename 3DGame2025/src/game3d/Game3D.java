package game3d;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GraphicsConfiguration;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
import java.net.URL;

import javax.media.j3d.Alpha;
import javax.media.j3d.AmbientLight;
import javax.media.j3d.Appearance;
import javax.media.j3d.AudioDevice;
import javax.media.j3d.Background;
import javax.media.j3d.BackgroundSound;
import javax.media.j3d.Billboard;
import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.media.j3d.ColoringAttributes;
import javax.media.j3d.DistanceLOD;
import javax.media.j3d.Font3D;
import javax.media.j3d.FontExtrusion;
import javax.media.j3d.GeometryArray;
import javax.media.j3d.ImageComponent2D;
import javax.media.j3d.Material;
import javax.media.j3d.MediaContainer;
import javax.media.j3d.Morph;
import javax.media.j3d.OrderedGroup;
import javax.media.j3d.PointLight;
import javax.media.j3d.PolygonAttributes;
import javax.media.j3d.RotationInterpolator;
import javax.media.j3d.Shape3D;
import javax.media.j3d.Sound;
import javax.media.j3d.SpotLight;
import javax.media.j3d.Switch;
import javax.media.j3d.Text3D;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.media.j3d.TransparencyAttributes;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JToolBar;
import javax.vecmath.AxisAngle4d;
import javax.vecmath.Color3f;
import javax.vecmath.Point3d;
import javax.vecmath.Point3f;
import javax.vecmath.Vector3d;
import javax.vecmath.Vector3f;

import com.sun.j3d.audioengines.javasound.JavaSoundMixer;
import com.sun.j3d.utils.behaviors.keyboard.KeyNavigatorBehavior;
import com.sun.j3d.utils.behaviors.mouse.MouseRotate;
import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.geometry.Box;
import com.sun.j3d.utils.geometry.ColorCube;
import com.sun.j3d.utils.geometry.GeometryInfo;
import com.sun.j3d.utils.geometry.NormalGenerator;
import com.sun.j3d.utils.geometry.Primitive;
import com.sun.j3d.utils.geometry.Sphere;
import com.sun.j3d.utils.picking.PickCanvas;
import com.sun.j3d.utils.picking.PickResult;
import com.sun.j3d.utils.picking.PickTool;
import com.sun.j3d.utils.universe.SimpleUniverse;

import javax.swing.JFrame;

import cglib2d.utilities.Utils;
import cglib3d.shapes.ImagePanel;
import game3d.appearence.MyMaterials;
import game3d.appearence.TextureAppearance;
import game3d.objects.Axes;
import game3d.objects.ChristmasTree;
import game3d.objects.Floor_2025;
import game3d.objects.GiftBox;
import game3d.objects.MorphPyramid;
import game3d.objects.Pyramid;
import game3d.objects.Sofa;
import game3d.objects.DogHouse;
import game3d.objects.Table3D;
import game3d.objects.ViewPosition;

public class Game3D extends JFrame implements MouseListener{

	BoundingSphere bounds = new BoundingSphere(new Point3d(0.0, 0.0, 0.0), 10.0);
	Background background = null;
	ImageComponent2D dayImage = null;
	ImageComponent2D nightImage = null;
	PickCanvas pickCanvas;
	
	boolean isDay = true; // Serve para saber se estamos de dia ou de noite
	
	// variaveis para o som
	BackgroundSound soundFire = null; 
    BackgroundSound soundTrain = null; 
    
    MediaContainer fireMedia = null;
    MediaContainer trainMedia = null;
    
    boolean isFireSound = true;

	public static void main(String[] args) {
		Frame frame = new Game3D();
		frame.setPreferredSize(new Dimension(1200, 800));
		frame.setTitle("Scene 3D");

		frame.pack();
		frame.setVisible(true);
		
	}

	public Game3D() {

		GraphicsConfiguration gc = SimpleUniverse.getPreferredConfiguration();
		Canvas3D cv = new Canvas3D(gc);
		cv.addMouseListener(this);

		setLayout(new BorderLayout());
		add(cv, BorderLayout.CENTER);

		SimpleUniverse su = new SimpleUniverse(cv);
		
		// --- adicionar o menu e a toolbar aqui no construtor ---
        
        // toolbar
		JToolBar toolBar = new JToolBar();
		JButton btnSom = new JButton("Mudar som");
        btnSom.addActionListener(e -> {
            // verificar se os sons ja foram criados
            if (soundFire != null && soundTrain != null) {
                if (isFireSound) {
                    soundFire.setEnable(false);
                    soundTrain.setEnable(true);
                    isFireSound = false;
                    System.out.println("comboio");
                } else {
                    soundTrain.setEnable(false);
                    soundFire.setEnable(true);
                    isFireSound = true;
                    System.out.println("lareira");
                }
            }
        });
	    toolBar.add(btnSom);
	    add(toolBar, BorderLayout.NORTH);
        
        // menu
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem exitItem = new JMenuItem("Exit");

        menu.add(exitItem);
        menuBar.add(menu);
        
        setJMenuBar(menuBar); 
        exitItem.addActionListener(e -> System.exit(0));
		
		// Create a personalized point of view
		Transform3D viewTr = new Transform3D();
		viewTr.lookAt(new Point3d(0, 2, 4), new Point3d(0.0, 0.0, 0.0), new Vector3d(0.0, 1.0, 0.0));
		viewTr.invert();
		su.getViewingPlatform().getViewPlatformTransform().setTransform(viewTr);

		BranchGroup bg = createSceneGraph();
		bg.compile();
		su.addBranchGraph(bg);
		
		AudioDevice audioDev = new JavaSoundMixer(su.getViewer().getPhysicalEnvironment());
		audioDev.initialize();

		OrbitBehavior orbit = new OrbitBehavior(cv);
		orbit.setSchedulingBounds(bounds);
		su.getViewingPlatform().setViewPlatformBehavior(orbit);

		WindowListener wl = new WindowAdapter() {
			public void windowClosing(java.awt.event.WindowEvent e) {
				System.exit(0);
			}
		};

		addWindowListener(wl);
		
		// --- PICKING ---
		pickCanvas = new PickCanvas(cv, bg);
		pickCanvas.setMode(PickTool.GEOMETRY);
		pickCanvas.setTolerance(5.0f); // dar margem de erro ao clique
	}

	private BranchGroup createSceneGraph() {
		BranchGroup root = new BranchGroup();
		OrderedGroup og = new OrderedGroup();
		
		// ========== Geral ==========

		// --- Axes ---
		Axes axes = new Axes(new Color3f(Color.RED), 5, 0.6f);
		root.addChild(axes);
		
		addAxesLetter(root, "X", 0.7f, 0f, 0f);	//adiconar letra nas axes
		addAxesLetter(root, "Y", 0f, 0.7f, 0f);	//adiconar letra nas axes
		addAxesLetter(root, "Z", 0f, 0f, 0.7f);	//adiconar letra nas axes

		// --- BackGround ---
		// CARREGAR A IMAGEM DE DIA 
        BufferedImage biDay = Utils.getImage(this, "images/ceu.jpg");
        dayImage = new ImageComponent2D(ImageComponent2D.FORMAT_RGB, biDay);
        // CARREGAR A IMAGEM DE NOITE
        BufferedImage biNight = Utils.getImage(this, "images/ceunoite.jpg");
        nightImage = new ImageComponent2D(ImageComponent2D.FORMAT_RGB, biNight);
        // CRIAR O FUNDO
        background = new Background();
        // Começamos com a imagem de Dia
        background.setImage(dayImage);
        // Definir os limites (obrigatório)
        background.setApplicationBounds(bounds);
        // DAR PERMISSÃO
        background.setCapability(Background.ALLOW_IMAGE_WRITE);
        root.addChild(background);
		
        
		// ========== Floor ==========
		
		Transform3D tFloor = new Transform3D();
		tFloor.setTranslation(new Vector3f(0.0f, -0.001f, 0.0f)); 	//aqui foi feita uma translacao para o chao ficar ligeiramente por baixo de todos os objetos
		TransformGroup tgFloor = new TransformGroup(tFloor);
		Floor_2025 floor = new Floor_2025(21, -1.5f, 1.5f, new Color3f(Color.WHITE), new Color3f(Color.DARK_GRAY), true);
		tgFloor.addChild(floor);
		root.addChild(tgFloor);
		
		
		// ========== Objetos ==========
		
		// --- Table ---
		// Criar uma aparência simples (castanha) para a mesa
	    Material matMesa = new MyMaterials(MyMaterials.WOOD);
	    Appearance appMesa = new TextureAppearance(this, "images/madeiramesa.jpg", matMesa, true, false);
	    matMesa.setDiffuseColor(new Color3f(0.4f, 0.2f, 0.0f)); // Castanho madeira
	    
	    // Criar a mesa
	    Table3D table = new Table3D(0.9f, 0.35f, 0.5f, appMesa);
	    
	    // Posicionar na sala
	    TransformGroup tgTable = new TransformGroup();
	    Transform3D trTable = new Transform3D();
	    trTable.setTranslation(new Vector3d(0.0f, 0.0f, 0.0f)); // Mete onde quiseres
	    tgTable.setTransform(trTable);
	    tgTable.addChild(table);
	    root.addChild(tgTable);
        
	    // --- Arvore de natal ---
	    //Tronco
	    Material matTronco = new MyMaterials(MyMaterials.WOOD);
	    Appearance appTronco = new TextureAppearance(this, "images/madeiramesa.jpg", matTronco, true, false);
	    matTronco.setDiffuseColor(new Color3f(0.4f, 0.2f, 0.0f));
	    
	    //Folhas
	    Material matFolha = new MyMaterials(MyMaterials.PINE_LEAVES);
	    Appearance appFolha = new TextureAppearance(this, "images/folhas.jpg", matFolha, true, true);
	    matFolha.setDiffuseColor(new Color3f(0.0f, 0.8f, 0.0f));
	    
	    ChristmasTree arvoreDeNatal = new ChristmasTree(0.1f, 0.2f, 0.3f, 0.8f, appTronco, appFolha);
	    
	    //posicionamento
	    Transform3D trArvore = new Transform3D();
	    trArvore.setTranslation(new Vector3d( -1.0f, 0f, -1.0f));
	    TransformGroup tgArvore = new TransformGroup(trArvore);
	  
	    root.addChild(tgArvore);
	    tgArvore.addChild(arvoreDeNatal);
	    
	    // --- FirePlace ---
	    Material matFire = new MyMaterials(MyMaterials.BRICK);
	    Appearance appFire = new TextureAppearance(this, "images/fireplace.png", matFire, true, false);
	    
	    int flags = Primitive.GENERATE_NORMALS | Primitive.GENERATE_TEXTURE_COORDS;
		Box fireBox = new Box(0.2f, 0.2f, 0.2f, flags, appFire);

		TransformGroup tgFire = new TransformGroup();
		Transform3D trFire = new Transform3D();
		
		trFire.setTranslation(new Vector3d(1.25f, 0.2f, -1.25f));
		trFire.setRotation(new AxisAngle4d(0, 1, 0, Math.toRadians(-45)));
		
		tgFire.setTransform(trFire);
		tgFire.addChild(fireBox);
		
		root.addChild(tgFire);
	    
	    
	    // --- Custom geometries ---
	    // --- Piramide ---
	    
	    Material matPiramide = new MyMaterials(MyMaterials.PAPER);
	    Appearance appPiramide = new TextureAppearance(this, "images/embrulho1.jpg", matPiramide, true, true);
	    
	    Pyramid piramidePrenda = new Pyramid(appPiramide);
	    
	    //posicionamento
	    Transform3D trPiramidePrenda = new Transform3D();
	    trPiramidePrenda.setScale(0.1f);
	    trPiramidePrenda.setRotation(new AxisAngle4d(0, 1, 0, Math.toRadians(-25)));
	    trPiramidePrenda.setTranslation(new Vector3d( -0.85f, 0f, -0.8f));
	    TransformGroup tgPiramidePrenda = new TransformGroup(trPiramidePrenda);
	    
	    root.addChild(tgPiramidePrenda);
	    tgPiramidePrenda.addChild(piramidePrenda);
	    
	    // --- GiftBox RotationInterpolar---
	    Material matGiftBox = new MyMaterials(MyMaterials.PAPER);
	    Appearance appGiftBox = new TextureAppearance(this, "images/embrulho2.jpg", matGiftBox, true, false);
	    
	    GiftBox giftBox = new GiftBox(appGiftBox);
	    
	    // infinita 
	    Alpha alphaRotation = new Alpha(-1, 4000);
	    
	    TransformGroup tgSpin = new TransformGroup();
	    tgSpin.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);
	    
	    RotationInterpolator rotator = new RotationInterpolator(alphaRotation, tgSpin);
	    rotator.setSchedulingBounds(bounds);
	    
	    tgSpin.addChild(rotator);
	    tgSpin.addChild(giftBox);
	    
	    // posicionamento
	    Transform3D trPosicaoCaixa = new Transform3D();
	    trPosicaoCaixa.setScale(0.25f);
	    trPosicaoCaixa.setTranslation(new Vector3d(-0.55f, 0f, -1.0f));
	    
	    TransformGroup tgPosicaoCaixa = new TransformGroup(trPosicaoCaixa);
	    
	    root.addChild(tgPosicaoCaixa);
	    tgPosicaoCaixa.addChild(tgSpin);
	    
	    // --- Advanced Geometries with GeometryInfo ---
	    // --- Sofa ---
	    Material matSofa = new MyMaterials(MyMaterials.CLOTH);
	    Appearance appSofa = new TextureAppearance(this, "images/tecidosofa.jpg", matSofa, true, true);
	    
	    Sofa sofa = new Sofa(appSofa);

	    TransformGroup tgSofa = new TransformGroup();
	    Transform3D trSofa = new Transform3D();
	    
	    trSofa.setScale(0.5);
	    trSofa.setTranslation(new Vector3d(0f, 0f, 1f));
	    
	    tgSofa.setTransform(trSofa);
	    
	    tgSofa.addChild(sofa);
	    root.addChild(tgSofa);
	    
	    // --- DogHouse ---
	    Material matDH = new MyMaterials(MyMaterials.BRONZE);
	    Appearance appDH = new Appearance();
	    appDH.setMaterial(matDH);
	    
	    DogHouse DH = new DogHouse(appDH);
	    
	    TransformGroup tgDH = new TransformGroup();
	    
	    // permissoes
	    tgDH.setCapability(TransformGroup.ALLOW_TRANSFORM_READ);
	    tgDH.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);
	    
	    // posicao inicial
	    Transform3D trDH = new Transform3D();
	    trDH.setScale(0.2);
	    trDH.setTranslation(new Vector3d(0.75f, 0f, -1f));
	    tgDH.setTransform(trDH);
	    
	    tgDH.addChild(DH);
	    root.addChild(tgDH);
	    
	    // KeyNavigatorBehavior
	    KeyNavigatorBehavior keyNav = new KeyNavigatorBehavior(tgDH);
	    keyNav.setSchedulingBounds(bounds);
	    root.addChild(keyNav);
	    
	    // --- Texto 3d com “simple” attributes ---

		Font3D font3d = new Font3D(new Font("Arial", Font.BOLD, 1), new FontExtrusion());
		Text3D textGeom = new Text3D(font3d, "Projeto 3D");
		textGeom.setAlignment(Text3D.ALIGN_CENTER);

		Appearance textApp = new Appearance();

		// ColoringAttributes
		ColoringAttributes caText = new ColoringAttributes();
		caText.setColor(1.0f, 1.0f, 0.0f);
		caText.setShadeModel(ColoringAttributes.SHADE_GOURAUD); // suavizar
		textApp.setColoringAttributes(caText);

		// PolygonAttributes 
		PolygonAttributes paText = new PolygonAttributes();
		paText.setCullFace(PolygonAttributes.CULL_NONE); // desenha frente e tras
		paText.setPolygonMode(PolygonAttributes.POLYGON_FILL); //preenchido
		textApp.setPolygonAttributes(paText);
		
		// TransparencyAttributes
		TransparencyAttributes taText = new TransparencyAttributes();
		taText.setTransparencyMode(TransparencyAttributes.BLENDED);
		taText.setTransparency(0.5f);
		textApp.setTransparencyAttributes(taText);

		Shape3D textShape = new Shape3D(textGeom, textApp);

		// posicionamento
		TransformGroup tgText = new TransformGroup();
		Transform3D trText = new Transform3D();
		trText.setScale(0.3);
		trText.setTranslation(new Vector3d(0.0, 0.2, 2.0));
		
		tgText.setTransform(trText);
		tgText.addChild(textShape);
		root.addChild(tgText);
	    
		// --- Billboard --- 
		//tg para posicionamento na arvore
		Transform3D trPosicaoArvore = new Transform3D();
		trPosicaoArvore.setTranslation(new Vector3d(-1.0, 0.0, -1.0));
		TransformGroup tgPosicaoArvore = new TransformGroup(trPosicaoArvore);
		og.addChild(tgPosicaoArvore);

		TransformGroup bbTg = new TransformGroup();
		bbTg.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);
		tgPosicaoArvore.addChild(bbTg);

		//rotacao
		Billboard bb = new Billboard(bbTg, Billboard.ROTATE_ABOUT_AXIS, new Vector3f(0f, 1f, 0f));
		bb.setSchedulingBounds(bounds);
		root.addChild(bb);

		// ajustar tamanho e distancia do centro da arvore
		Transform3D trImagem = new Transform3D();
		trImagem.setTranslation(new Vector3d(0f, 0.2f, 0.7f));
		TransformGroup tgImagem = new TransformGroup(trImagem);
		ImagePanel imagePanel = new ImagePanel(this, "images/train.png", 0.5f);

		// montar a hierarquia final
		bbTg.addChild(tgImagem);
		tgImagem.addChild(imagePanel);
		
		// --- MORPH ---
	    GeometryArray[] geoms = new GeometryArray[2];
	    // Alta 
	    geoms[0] = MorphPyramid.createGeometry(1.0f); 
	    // Baixa
	    geoms[1] = MorphPyramid.createGeometry(0.2f);
	    
	    // criar a aparencia laranja
	    Appearance appMorph = new Appearance();
	    Material matMorph = new Material();
	    matMorph.setDiffuseColor(new Color3f(1.0f, 0.5f, 0.5f));
	    appMorph.setMaterial(matMorph);
	    
	    // criar o objeto morph
	    Morph morph = new Morph(geoms, appMorph);
	    morph.setCapability(Morph.ALLOW_WEIGHTS_READ);
	    morph.setCapability(Morph.ALLOW_WEIGHTS_WRITE);
	    
	    // animacao
	    Alpha alpha = new Alpha(-1, Alpha.INCREASING_ENABLE | Alpha.DECREASING_ENABLE, 0, 0, 2000, 0, 0, 2000, 0, 0);
	            
	    MorphingBehavior3D morphBehavior = new MorphingBehavior3D(morph, alpha);
	    morphBehavior.setSchedulingBounds(bounds);
	    
	    // posicionar e adicionar a cena
	    Transform3D trMorph = new Transform3D();
	    trMorph.setTranslation(new Vector3d(1.1f, 0f, 1.0f));
	    TransformGroup tgMorph = new TransformGroup(trMorph);
	    
	    tgMorph.addChild(morph);
	    root.addChild(tgMorph);
	    root.addChild(morphBehavior);
	    

	    // --- LOD ---
	    Switch sw = new Switch();
	    sw.setCapability(Switch.ALLOW_SWITCH_WRITE);
	    
	    // nivel 0 
	    Appearance appPerto = new Appearance();
	    appPerto = new TextureAppearance(this, "images/earth1.jpg", new Material(), true, false); 
	    sw.addChild(new Sphere(0.4f, Sphere.GENERATE_NORMALS | Sphere.GENERATE_TEXTURE_COORDS, 60, appPerto));
	    
	    // nivel 1
	    Appearance appMedio = new Appearance();
	    Material matMedio = new Material();
	    matMedio.setDiffuseColor(new Color3f(0f, 0f, 1f)); // azul
	    appMedio.setMaterial(matMedio);
	    sw.addChild(new Sphere(0.4f, Sphere.GENERATE_NORMALS, 15, appMedio)); // 15 nas divisoes, fica menos redonda
	    
	    // nivel 2
	    Appearance appMax = new Appearance();
	    Material matMax = new Material();
	    matMax.setDiffuseColor(new Color3f(0f, 0.1f, 1f)); // azul
	    appMax.setMaterial(matMax);
	    sw.addChild(new Sphere(0.4f, Sphere.GENERATE_NORMALS, 5, appMax)); // 5 nas divisoes, fica menos redonda
	    
	    float[] distancias = { 15.0f, 30.0f }; 
	    
	    DistanceLOD lod = new DistanceLOD(distancias);
	    lod.addSwitch(sw);
	    lod.setSchedulingBounds(bounds);
	    
	    // posicionamento
	    TransformGroup tgLOD = new TransformGroup();
	    Transform3D trLOD = new Transform3D();
	    trLOD.setTranslation(new Vector3d(-1.1, 0.4, 0.8)); 
	    tgLOD.setTransform(trLOD);
	    
	    tgLOD.addChild(sw); // adicionar o switch ao tg
	    
	    root.addChild(tgLOD); 
	    root.addChild(lod);   
		
		// --- Bola Azul Picking ---
		Appearance appBlue = new Appearance();
		Material matBlue = new Material();
		matBlue.setDiffuseColor(new Color3f(Color.BLUE)); // Cor azul
		matBlue.setSpecularColor(new Color3f(Color.WHITE)); // Brilho branco
		matBlue.setShininess(50f);
		appBlue.setMaterial(matBlue);

		Sphere pickingSphere = new Sphere(0.25f, appBlue);
		
		//tg para Picking
		TransformGroup tgPickingSphere = new TransformGroup();

		tgPickingSphere.setCapability(TransformGroup.ENABLE_PICK_REPORTING);
		tgPickingSphere.setCapability(TransformGroup.ALLOW_TRANSFORM_READ);
		tgPickingSphere.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);

		tgPickingSphere.setUserData("bola_azul");
															
		Transform3D trPicking = new Transform3D();
		trPicking.setTranslation(new Vector3d(0.1f, 0.25f, -1f));
		tgPickingSphere.setTransform(trPicking);

		tgPickingSphere.addChild(pickingSphere);
		root.addChild(tgPickingSphere);
	
		// --- Globe Mouse Rotate---

	    Material matGlobe = new MyMaterials(MyMaterials.PAPER);
	    
	    Appearance appGlobe = new TextureAppearance(this, "images/earth1.jpg", matGlobe, true, false);

		Sphere esfera = new Sphere(0.25f, Sphere.GENERATE_NORMALS | Sphere.GENERATE_TEXTURE_COORDS, appGlobe);

		TransformGroup tgGlobe = new TransformGroup();
		
		// permissoes
		tgGlobe.setCapability(TransformGroup.ALLOW_TRANSFORM_READ);
		tgGlobe.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);

		// definir a posicao inicial
		Transform3D trGlobe = new Transform3D();
		trGlobe.setTranslation(new Vector3d(1.2f, 0.25f, 0f));
		tgGlobe.setTransform(trGlobe);

		tgGlobe.addChild(esfera);
		root.addChild(tgGlobe);

		// adicionar o mouse rotate
		MouseRotate rotatorGlobe = new MouseRotate();
		rotatorGlobe.setTransformGroup(tgGlobe);
		rotatorGlobe.setSchedulingBounds(bounds);
		root.addChild(rotatorGlobe);

	    // ========== Light ==========
	    
		// --- Luz ambiente --- 
		AmbientLight aLight = new AmbientLight(true, new Color3f(Color.WHITE));
		aLight.setInfluencingBounds(bounds);
		root.addChild(aLight);
	    
		// --- Ponto de luz --- 
		PointLight pLight = new PointLight(new Color3f(Color.white), new Point3f(1f ,1f, 1f), new Point3f(1f, 0.1f,0f));
		pLight.setInfluencingBounds(bounds);
		root.addChild(pLight);
		
		//ponto para vermos onde esta a luz
		Point3f pLightPos = new Point3f();
		pLight.getPosition(pLightPos);
		root.addChild(new ViewPosition(pLightPos, new Color3f(Color.yellow), 40));
	    
		// --- Spotlight de luz --- 
		SpotLight fireLight = new SpotLight(new Color3f(1.0f, 0.5f, 0.0f), new Point3f(1.05f, 0.35f, -1.05f), new Point3f(1f, 0f, 0f), new Vector3f(-0.5f, -1.0f, 0.5f), (float) (Math.PI / 4.0), 10f);
	    fireLight.setInfluencingBounds(bounds);
	    root.addChild(fireLight);
	        
		//ponto para vermos onde esta a luz
	    Point3f fireLightPos = new Point3f();
	    fireLight.getPosition(fireLightPos);
	    root.addChild(new ViewPosition(fireLightPos, new Color3f(1.0f, 0.5f, 0.0f), 20));	
	    
	    
		root.addChild(og);
		
		// ========== SOM ==========
		// som do fogo
	    URL urlFire = this.getClass().getClassLoader().getResource("sounds/fire.wav");
	    MediaContainer fireMedia = new MediaContainer(urlFire);
	    
	    soundFire = new BackgroundSound();
	    soundFire.setSoundData(fireMedia);
	    soundFire.setLoop(Sound.INFINITE_LOOPS);
	    soundFire.setSchedulingBounds(bounds);
	    soundFire.setCapability(Sound.ALLOW_ENABLE_WRITE);
	    soundFire.setEnable(true);
	    root.addChild(soundFire);

	    // som do comboio
	    URL urlTrain = this.getClass().getClassLoader().getResource("sounds/train.wav");
	    MediaContainer trainMedia = new MediaContainer(urlTrain);

	    soundTrain = new BackgroundSound();
	    soundTrain.setSoundData(trainMedia);
	    soundTrain.setLoop(Sound.INFINITE_LOOPS);
	    soundTrain.setSchedulingBounds(bounds);
	    soundTrain.setCapability(Sound.ALLOW_ENABLE_WRITE);
	    soundTrain.setEnable(false);
	    root.addChild(soundTrain);
		
		return root;
	}
	
	private void addAxesLetter(BranchGroup root, String letra, float x, float y, float z) {
	    // definir a fonte tipo arial senao nao da
	    Font3D fonte = new Font3D(new Font("Arial", Font.BOLD, 1), new FontExtrusion()); //para criar espessura FontExtrusion()
	    
	    // criar o texto com a letra que mandamos
	    Text3D texto = new Text3D(fonte, letra);
	    
	    // criar a aparencia que vai guardar as propriedades da luz
	    Appearance app = new Appearance();
	    
	    // criar o material para a letra brilhar com a luz
	    Material mat = new Material();
	    
	    // meter o material dentro da aparencia
	    app.setMaterial(mat);
	    
	    // criar o objeto que se ve na tela sem material nem nada
	    Shape3D shape = new Shape3D(texto, app);
	    
	    // mudar a posicao senao fica tudo encavalado no zero
	    Transform3D pos = new Transform3D();
	    pos.setTranslation(new Vector3f(x, y, z));
	    pos.setScale(0.2); // meter a escala para nao ficar gigante
	    
	    TransformGroup tg = new TransformGroup(pos);
	    tg.addChild(shape);
	    root.addChild(tg);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	    // Onde o rato clico
	    pickCanvas.setShapeLocation(e);

	    PickResult result = pickCanvas.pickClosest();

	    // Verificar se o raio acertou em alguma coisa 
	    if (result != null) {
	    	
	        TransformGroup tg = (TransformGroup) result.getNode(PickResult.TRANSFORM_GROUP);

	        if (tg != null) {
	            String nomeDoObjeto = (String) tg.getUserData();

	            if (nomeDoObjeto != null && nomeDoObjeto.equals("bola_azul")) {
	                System.out.println("Clicaste na bola");

	                Transform3D tr = new Transform3D();
	                tg.getTransform(tr);

	                double escalaAtual = tr.getScale();

	                if(escalaAtual < 1.5) {
	                	System.out.println("Encheste na bola");
	                	tr.setTranslation(new Vector3d(0.1f, 0.5f, -1f));
	                    tr.setScale(2.0); 
	                } else {
	                	System.out.println("Esvaziaste na bola");
	                	tr.setTranslation(new Vector3d(0.1f, 0.25f, -1f));
	                    tr.setScale(1.0);
	                }
	                tg.setTransform(tr);
	            }
	        }
	    }
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

}