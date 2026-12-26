importar networkx como nx

import matplotlib.pyplot as plt

aristas = [('A', 'B', 11), ('A', 'F', 21), ('B', 'E', 3), ('E', 'D', 10), ('E', 'I', 9) \

       , ('E', 'D', 10), ('I', 'H', 8), ('H', 'D', 15), ('I', 'F', 19), ('I', 'J', 9) \

       , ('J', 'G', 7), ('E', 'D', 10), ('F', 'G', 28), ('F', 'J', 30), ('F', 'C', 25)]

vértices=["A", "B", "C", "D", "E", "F", "G", "H", "I"]

Grafo = nx.DiGraph()

Grafo.add_nodes_from(vertices)

#Grafo.add_node("A") # add_node("n") agrega "n" como nodo del gráfico

#Grafo.add_node("B")

#Grafo.add_node("C")

#Grafo.add_node("D")

#Grafo.add_node("E")

#Grafo.add_node("F")

#Grafo.add_node("G")

#Grafo.add_node("H")

#Grafo.add_node("I")

Grafo.add_weighted_edges_from(aristas)

GrafoND = nx.Graph()

GrafoND.add_nodes_from(vertices)

GrafoND.add_weighted_edges_from(aristas)

imprimir("dijkstra")

print(nx.dijkstra_path(Grafo, 'A', 'C'))

#print(nx.dijkstra_path(Grafo, 'B', 'A'))

nx.draw(Grafo, pos=nx.circular_layout(Grafo), node_color='r', edge_color='b', with_labels=True)

#nx.draw_networkx_edge_labels(Grafo, pos=nx.spring_layout(Grafo))

plt.show()

T=nx.minimum_spanning_tree(GrafoND) # Kruskal

print(sorted(T.edges(data=True)))

G=nx.algorithms.coloring.strategy_connected_sequential(Grafo, ["rojo", "azul", "amarillo"], traversal='bfs')

G=nx.algorithms.coloring.greedy_color(GrafoND, strategy='largest_first', interchange=False)

imprimir("coloreo")

imprimir (G)
