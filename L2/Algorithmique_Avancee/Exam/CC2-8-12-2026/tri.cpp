

#include <iostream>
#include <fstream>
#include <algorithm>
#include "tri.h"

using namespace std;


/****************************************/
/* Objectif : Constructeur

/****************************************/
tas::tas(int max)
{
	this->max = max;
	T = new int[max];	
	n = 0;
}

/****************************************/
/* Objectif : Constructeur

/****************************************/
tas::tas(char* filename){
	ifstream file(filename);
	int nb,tmp;

	file >> nb; 

	T = new int[nb];	
	n = 0;
	for(int i = 0; i < nb ; i++){
		file >> tmp;	
		insertion(tmp);
	}
	file.close();

}


/****************************************/
/* Objectif : Echange

/****************************************/
void tas::echange(int &a, int &b)
{
	int tmp = a;
	a = b;
	b = tmp;
}


/****************************************/
/* Objectif : Affichage

/****************************************/
void tas::affiche()
{
	cout << "T =";
	for(int i = 0; i < n; i++)
		cout << " " <<  T[i];
	cout << endl;
}

/****************************************/
/* Objectif : Insertion d'un entier x

/****************************************/
void tas::insertion(int x)
{
    // !!! A FAIRE !!! //
}

/****************************************/
/* Objectif : Reorganiser en un tas à partir de l'élément T[j]

/****************************************/
void tas::reorganiser(int j)
{
	// !!! A FAIRE !!! //
}

/****************************************/
/* Objectif : renvoie de l'élément de la valeur minimale et réorganisation du tableau

/****************************************/
int tas::suppression()
{
    // !!! A FAIRE !!! //
    return(0);
}

/****************************************/
/* Objectif : Tri du tableau T

/****************************************/
void tas::tri()
{
    // !!! A FAIRE !!! //
}

