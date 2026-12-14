

/****************************************/
/* Classe Tas				*/
/****************************************/
class tas{
	int* T;
	int max; 
	int n;
	public :
	tas(int max = 100);
	tas(char* filename);
	void affiche();
	void echange(int &a, int &b);
	void insertion(int x);
	void reorganiser(int j);
	int suppression();
	void tri();
};
