package Linking;


/**
 * Test de connexion avec la base de donnée
 */
public class Test 
{
	public static void main(String[] args)
	{
		Connexion.connectR();
		Connexion.disconnect();
	}

}
