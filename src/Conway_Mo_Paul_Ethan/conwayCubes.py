# Mo Spiegel | 4B 

from pathlib import Path
import copy

space = [[]] # start with one z-layer by default

# explicit 1path to the file
filePath = Path(__file__).parent / "startingConfig.txt"

# parse the file
with open(filePath, "r") as file:
    lines = file.readlines()
    lines = [i.strip() for i in lines]

    for line in lines:
        if line == "": # line break denotes new z-coord
            space.append([]) # append new z layer
        else:
            space[-1].append([]) # append new y layer
            for x in line:
                space[-1][-1].append(x) # append new value (x-coord)

def zoomSpace(zAppend = False, zInsert = False, yAppend = False, yInsert = False, xAppend = False, xInsert= False):
    global space
    if zAppend:
        space.append([
            ["." for l in range(len(space[0][0]))] # new empty slot for each x
            for m in range(len(space[0])) # new y layer for each y
        ])
    elif zInsert:
        space.insert(0, [ # insert at the start of the list
            ["." for l in range(len(space[0][0]))] # new empty slot for each x
            for m in range(len(space[0])) # new y layer for each y
        ])

    if yAppend:
        for zLayer in range(len(space)): 
            space[zLayer].append( # append a new y to each z
            ["." for l in range(len(space[0][0]))] # new empty slot for each x
        )
    elif yInsert:
        for zLayer in range(len(space)):
            space[zLayer].insert(0,
            ["." for l in range(len(space[0][0]))] # new empty slot for each x
        )

    if xAppend:
        for zLayer in range(len(space)):
            for yLayer in range(len(space[zLayer])):
                space[zLayer][yLayer].append(".")
    elif xInsert:
        for zLayer in range(len(space)):
            for yLayer in range(len(space[zLayer])):
                space[zLayer][yLayer].insert(0,".")

def shiftCoords(axis, activationList, deActivationList): # shifts the activation/deactivation coords upon new insertions
    
    if axis == "z":
        returnVal_activation = [ 
            [i[0]+1] + i[1:] for i in activationList
        ]
        returnVal_deActivation = [ 
            [i[0]+1] + i[1:] for i in deActivationList
        ]
    elif axis == "y":
        returnVal_activation = [ 
            [i[0]] + [i[1]+1] + [i[2]] for i in activationList
        ]
        returnVal_deActivation = [ 
            [i[0]] + [i[1]+1] + [i[2]] for i in deActivationList
        ]
    elif axis == "x":
        returnVal_activation = [ 
            i[0:2] + [i[2]+1] for i in activationList
        ]
        returnVal_deActivation = [ 
            i[0:2] + [i[2]+1] for i in deActivationList
        ]

    return(returnVal_activation,returnVal_deActivation)

def update():

    activationList = [] # list of coordinates to activate
    deActivationList = [] # list of coordinates to deactivate

    # flip these if new coordinate layers are to be inserted
    xShift = False
    yShift = False
    zShift = False

    # flip these if a layer has been appended this update (avoid overappending)
    xAppended = False
    yAppended = False
    zAppended = False

    # OG space (space during update process subject to alteration)
    ogSpace = copy.deepcopy(space)

    # iterate over the full space
    for z in range(len(ogSpace)): # iterate over z
        for y in range(len(ogSpace[0])): # iterate over y
            for x in range(len(ogSpace[0][0])): # iterate over x
                
                activeCount = 0

                # iterate over all 26 adjacent cubes
                for i in range(-1,2): # iterate over all possible offsets: -1, 0, 1
                    for j in range(-1,2):  
                        for k in range(-1,2):
                            if not(z+i > len(ogSpace)-1 or y+j > len(ogSpace[0])-1 or x+k > len(ogSpace[0][0])-1 or z+i < 0 or y+j<0 or x+k<0):
                                if (i,j,k) != (0,0,0) and ogSpace[z+i][y+j][x+k] == "#": # neighbor value
                                    activeCount +=1

                            elif [z+i,y+j,x+k] not in activationList: # if neigshbor is out of bounds and not already accounted for

                                # add new regions to space if out
                                # of bound coord activates during this cycle

                                # decide if out of bound coord becomes active
                                activeCount_outbound = 0

                                activeNeighbors_outbound = [] # prevent double counting

                                if z+i > len(ogSpace)-1 or z+i < 0: 
                                    for j2 in range(-1,2):
                                        for k2 in range(-1,2):
                                            if not(z>=len(ogSpace) or y+j+j2>=len(ogSpace[0]) or x+k+k2>=len(ogSpace[0][0]) or z<0 or y+j+j2 < 0 or x+k+k2 <0):
                                                if ogSpace[z][y+j+j2][x+k+k2] == "#":
                                                    activeCount_outbound += 1
                                                    activeNeighbors_outbound.append((z,y+j+j2,x+k+k2))

                                elif y+j > len(ogSpace[0])-1 or y+j < 0: 
                                    for i2 in range(-1,2):
                                        for k2 in range(-1,2):
                                            if not(z+i+i2>=len(ogSpace) or y>=len(ogSpace[0]) or x+k+k2>=len(ogSpace[0][0]) or z+i+i2<0 or y < 0 or x+k+k2 <0):
                                                if ogSpace[z+i+i2][y][x+k+k2] == "#" and (z+i+i2,y,x+k+k2) not in activeNeighbors_outbound:
                                                    activeCount_outbound += 1
                                                    activeNeighbors_outbound.append((z+i+i2,y,x+k+k2))

                                elif x+k > len(ogSpace[0][0])-1 or x+k < 0: 
                                    for i2 in range(-1,2):
                                        for j2 in range(-1,2):
                                            if not(z+i+i2>=len(ogSpace) or y+j+j2>=len(ogSpace[0]) or x>=len(ogSpace[0][0]) or z+i+i2<0 or y+j+j2 < 0 or x<0):
                                                if ogSpace[z+i+i2][y+j+j2][x] == "#" and (z+i+i2,y+j+j2,x) not in activeNeighbors_outbound:
                                                    activeCount_outbound +=1

                                if activeCount_outbound == 3: # then the out of bound cell activates

                                    activationList.append([z+i, y+j, x+k]) # coords out out of bound cell

                                    # append new layers to the space     

                                    if z+i >= len(space)-int(zShift): #subtract int(zShift): if true, -> int(zShift) = 1, so subtract one to account for insertion
                                        zoomSpace(zAppend=True)
                                    elif z+i < 0 and not zShift:
                                        zoomSpace(zInsert=True)
                                        zShift = True # now will have to shift coords

                                    if y+j >= len(space[0])-int(yShift):
                                        zoomSpace(yAppend=True)
                                    elif y+j < 0 and not yShift:
                                        zoomSpace(yInsert=True)
                                        yShift = True

                                    if x+k >= len(space[0][0])-int(xShift):
                                        zoomSpace(xAppend=True)
                                    elif x+k < 0 and not xShift:
                                        zoomSpace(xInsert=True)
                                        xShift = True

                if ogSpace[z][y][x] == "#": 
                    if not(activeCount == 2 or activeCount == 3): 
                        deActivationList.append([z,y,x])
                else:
                    if activeCount == 3:
                        activationList.append([z,y,x])

    # shift/extend the space based on out of band points
    if zShift: activationList, deActivationList = shiftCoords("z", activationList, deActivationList) 
    if yShift: activationList, deActivationList = shiftCoords("y", activationList, deActivationList) 
    if xShift: activationList, deActivationList = shiftCoords("x", activationList, deActivationList) 

    # activate and deactivate cells
    for i in(activationList):
        space[i[0]][i[1]][i[2]] = "#"
    for i in(deActivationList):
        space[i[0]][i[1]][i[2]] = "."

def main():
    while True:
        try: cycleNum = int(input("how many cycles: "))
        except: print("input an integer. how many cycles:")
        else: break

    for cycle in range(cycleNum+1): # add 1 to account for starting config
        print("")
        print(f"Cycle {cycle}:")
        for i in range(len(space)):
            print("")
            print(f"z={i-int(0.5*len(space))}:")
            for j in range(len(space[i])):
                yOut = ""
                for k in space[i][j]:
                    yOut = f"{yOut}{k}"
                print(yOut)
        if cycle<cycleNum:
            update() # called after such that starting config is printed for cycle = 0

main()
