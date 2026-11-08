from collections import defaultdict
class Solution:
    def validTree(self, n: int, edges: List[List[int]]) -> bool:
        if len(edges) != n - 1:
            return False
        nodeMap = defaultdict(list)
    
        for node,conn in edges:
            nodeMap[node].append(conn)
            nodeMap[conn].append(node)
        ## 0:[1],1:[0,2,3,4],2:[1,3],3:[1,2],4:[1]
        visited = set()
        def is_valid(node, parent):
            visited.add(node)
            for adjs in nodeMap[node]:
                if adjs == parent:
                    continue
                if adjs in visited:
                    return False
                if not is_valid(adjs, node):
                    return False
            return True
        
        if not is_valid(0, -1):
            return False
    
        return len(visited) == n