import time
import sys
import random
import json
import threading
import os
from concurrent.futures import ThreadPoolExecutor


def kruskal_sequential(n, adj_matrix):
    edges = []
    for i in range(n):
        for j in range(i + 1, n):
            if adj_matrix[i][j] != 0:
                edges.append((adj_matrix[i][j], i, j))
    
    edges.sort()

    parent = list(range(n))
    def find(i):
        if parent[i] == i: return i
        parent[i] = find(parent[i])
        return parent[i]

    mst_weight = 0
    edges_count = 0
    for weight, u, v in edges:
        root_u = find(u)
        root_v = find(v)
        
        if root_u != root_v:
            parent[root_u] = root_v
            mst_weight += weight
            edges_count += 1
            if edges_count == n - 1: break
            
    return mst_weight

def kruskal_parallel(n, adj_matrix, num_threads=8):

    all_edges = []
    lock = threading.Lock()

    def collect_edges(start_row, end_row):
        local_edges = []
        for i in range(start_row, end_row):
            for j in range(i + 1, n):
                if adj_matrix[i][j] != 0:
                    local_edges.append((adj_matrix[i][j], i, j))
        with lock:
            all_edges.extend(local_edges)

    with ThreadPoolExecutor(max_workers=num_threads) as executor:
        chunk = (n + num_threads - 1) // num_threads
        for i in range(num_threads):
            s, e = i * chunk, min((i + 1) * chunk, n)
            executor.submit(collect_edges, s, e)

    all_edges.sort()

    parent = list(range(n))
    def find(i):
        if parent[i] == i: return i
        parent[i] = find(parent[i])
        return parent[i]

    mst_weight = 0
    edges_count = 0
    for weight, u, v in all_edges:
        root_u = find(u)
        root_v = find(v)
        if root_u != root_v:
            parent[root_u] = root_v
            mst_weight += weight
            edges_count += 1
            if edges_count == n - 1: break

    return mst_weight

def generate_data():
    try:
        n = int(input("Введіть кількість вершин: "))
        matrix = [[0] * n for _ in range(n)]
        for i in range(n):
            for j in range(i + 1, n):
                if random.random() < 0.4:
                    w = random.randint(10, 100) 
                    matrix[i][j] = matrix[j][i] = w
        print(f"Граф на {n} вершин згенеровано.")
        return matrix
    except ValueError:
        print("Введіть ціле число.")
        return None

def save_data(matrix):
    if not matrix: return print("Дані не згенеровано")
    name = input("Введіть назву файлу: ")
    with open(name, 'w') as f:
        json.dump(matrix, f)
    print(f"Дані збережено у {name}")

def load_data():
    name = input("Введіть назву файлу для зчитування: ")
    if os.path.exists(name):
        with open(name, 'r') as f:
            matrix = json.load(f)
        print(f"Зчитано граф на {len(matrix)} вершин.")
        return matrix
    print("Файл не знайдено.")
    return None

def main_menu():
    current_graph = None
    while True:
        print("1. Сформувати вхідні дані")
        print("2. Зберегти дані у файл")
        print("3. Зчитати дані з файлу")
        print("4. Виконати послідовний алгоритм")
        print("5. Виконати паралельний алгоритм")
        print("0. Вихід")
        
        choice = input("\nОберіть дію: ")

        if choice == '1':
            current_graph = generate_data()
        elif choice == '2':
            save_data(current_graph)
        elif choice == '3':
            current_graph = load_data()
        elif choice == '4':
            if current_graph:
                n = len(current_graph)
                start = time.time()
                res = kruskal_sequential(n, current_graph)
                duration = time.time() - start
                print(f"\nРезультат: {res}")
                print(f"час виконання: {duration:.4f} сек")
            else: print("Дані відсутні")
        elif choice == '5':
            if current_graph:
                n = len(current_graph)
                threads_count = int(input("Кількість потоків: "))
                start = time.time()
                res = kruskal_parallel(n, current_graph, threads_count)
                duration = time.time() - start
                print(f"\nРезультат: {res}")
                print(f"ЧАС ВИКОНАННЯ: {duration:.4f} сек")
            else: print("Дані відсутні")
        elif choice == '0':
            break
        else:
            print("Невірний вибір.")

if __name__ == "__main__":

    print(sys._is_gil_enabled())
    main_menu()