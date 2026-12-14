
#include <iostream>
#include <fstream>
#include <algorithm>

using namespace std;

#include "tri.h"

int main(int argc,char** argv)
{
	if(argc < 2)
		cout << "Nombre d'arguments insuffisants" << endl;
	else{
		tas heap(argv[1]);
		heap.affiche();
		heap.tri();
		heap.affiche();
	}

	return(1);
}
