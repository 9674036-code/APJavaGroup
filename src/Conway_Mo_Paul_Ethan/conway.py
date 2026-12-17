from pathlib import Path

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

def newLayers(z, y, x): # add new layers if necessary
    
    # try except blocks that add new coordinate layers

    print(space)

    # check if deeper neighbor z coord is out of range
    try: temp = space[z+1][0][0]
    except: space.append([
        ["." for i in range(len(space[0][0]))] # new empty slot for each x
        for i in range(len(space[0][0])) # new y layer for each y
    ])

    # check if the shallower neighbor z coord is out of range
    try: temp = space[z+1][0][0] 
    except: space.insert(0, [ # insert at the start of the list
        ["." for i in range(len(space[0][0]))] # new empty slot for each x
        for i in range(len(space[0][0])) # new y layer for each y
    ])

    # check if the higher neighbor y-coord is out of range
    try: temp = space[0][y+1][0]
    except: 
        for i in range(len(space)): # append a new y to each z
            space[i].append(
                ["." for i in range(len(space[0][0]))] # new empty slot for each x
            )
    
    # check if the lower neighbor y-coord is out of range
    try: temp = space[0][y-1][0]
    except: 
        for i in range(len(space)): # append a new y to each z
            space[i].insert(0, 
                ["." for i in range(len(space[0][0]))] # new empty slot for each x
            )

    # check if the right neighbor x coord is out of range
    try: temp = space[0][0][x+1] 
    except:
        for i in range(len(space)):
            for j in range(len(space)):
                space[i][j].append(".")

    # check if the left neighbor x coord is out of range
    try: temp = space[0][0][x-1] 
    except:
        for i in range(len(space)):
            for j in range(len(space)):
                space[i][j].insert(0,".")

    print(space)

def update():

    # NOTE six nested for loops :(

    # iterate over the full space
    for z in range(len(space)): # iterate over z
        for y in range(len(space[z])): # iterate over y
            for x in range(len(space[z][y])): # iterate over x
                newLayers(z,y,x)

                activeCount = 0
                # iterate over all 26 adjacent cubes
                for i in range(-1,2): # iterate over all possible offsets: -1, 0, 1
                    for j in range(-1,2):  
                        for k in range(-1,2):
                            neighbor = space[z+i][y+j][x+k] # neighbor value

                            if (i,j,k) != (0,0,0): # make sure the neighbor is not the current cell  
                                if neighbor == "#": activeCount += 1

                if space[z][y][x] == "#":
                    if not(activeCount == 2 or activeCount == 3): 
                        space[z][y][x] = "."
                else:
                    if activeCount == 3:
                        space[z][y][x]  = "#"

def main():
    while True:
        try: cycleNum = int(input("how many cycles: "))
        except: print("input an integer. how many cycles:")
        else: break

    for cycle in range(cycleNum):
        print(f"Cycle {cycle}:")
        update()
        for i in range(len(space)):
            print("")
            print("z=0:")
            for j in range(len(space[i])):
                yOut = ""
                for k in range(len(space[i][j])):
                    yOut += k
                print(yOut)

main()