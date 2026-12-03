JAVAC = javac
JAVAC_OPTIONS = -d build -sourcepath src
BUILD_PATH = build/jpoker
SRC_PATH = src/jpoker


all : part-1 part-2 part-3 app run

part-1: utils part-1-question1 part-1-question2 part-1-question3 run-part-1
part-2: utils src-part-1 part-2-question1 part-2-question2 part-2-question3 part-2-question4
part-3: utils src-part-2 part-3-question1 part-3-question2 part-3-question3 part-3-question4 part-3-question5 part-3-question6 part-3-question7 part-3-question8 part-3-question9 part-3-question10 part-3-question11



### Rules for the first part of the exercice ###
part-1-question1:
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/Card.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/CardColor.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/CardValue.java

part-1-question2:
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/CardsFactory.java

part-1-question3:
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/Hand.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/Deck.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/Pickable.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/App_part1.java

src-part-1: part-1-question1 part-1-question2 part-1-question3

run-part-1:
	java -cp build jpoker.App_part1





### Rules for the second part of the exercice ###
part-2-question1: src-part-1
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/SortedHand.java

part-2-question2: part-2-question1
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/Rank.java

part-2-question3: part-2-question2
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/RankMatch.java

part-2-question4: part-2-question3
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

src-part-2: part-2-question1 part-2-question2 part-2-question3 part-2-question4






### Rules for the third part of the exercice ###
part-3-question1: src-part-2
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/MinimumOccurrenceByValueRank.java

part-3-question2: part-3-question1
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/PairRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/ThreeOfKindRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/FourOfKindRank.java

part-3-question3: part-3-question2
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question4: part-3-question3
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/HighCardRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question5: part-3-question4 app run

part-3-question6: part-3-question4
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/TwoPairRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question7: part-3-question6
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/FlushRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question8: part-3-question7
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/StraightRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question9: part-3-question8
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/StraightFlushRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question10: part-3-question9
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/RoyalStraightFlushRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java

part-3-question11: part-3-question10
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/ranks/FullHouseRank.java
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/models/hand/RankedHand.java


utils:
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/utils/ConsoleColors.java

app :
	$(JAVAC) $(JAVAC_OPTIONS) $(SRC_PATH)/App.java

run:
	java -cp build jpoker.App

clean:
	rm -rf build


