import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class ListPanel extends javax.swing.JPanel {
    public ListPanel() {
        initComponents();
    }

    private final Chain chain = new Chain();
    private final ArrayList<String[]> pairs = new ArrayList<>();

    private void update(Runnable operation) {
        try {
            resultLabel.setText("Ready");
            operation.run();
            chainLabel.setText("List (" + chain.size() + ")   " + chain);
        } catch (IllegalArgumentException | IndexOutOfBoundsException error) {
            resultLabel.setText("Check the values and index.");
        }
    }

    private int value() {
        return Integer.parseInt(valueField.getText().trim());
    }

    private int index() {
        return Integer.parseInt(indexField.getText().trim());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        valueLabel = new javax.swing.JLabel();
        valueLabel.setText("Value");
        valueField = new javax.swing.JTextField();
        valueField.setText("7");
        indexLabel = new javax.swing.JLabel();
        indexLabel.setText("Index");
        indexField = new javax.swing.JTextField();
        indexField.setText("0");
        appendButton = new javax.swing.JButton();
        appendButton.setText("Append");
        appendButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                appendButtonActionPerformed(evt);
            }
        });
        insertButton = new javax.swing.JButton();
        insertButton.setText("Insert");
        insertButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertButtonActionPerformed(evt);
            }
        });
        removeButton = new javax.swing.JButton();
        removeButton.setText("Remove");
        removeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeButtonActionPerformed(evt);
            }
        });
        reverseButton = new javax.swing.JButton();
        reverseButton.setText("Reverse");
        reverseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reverseButtonActionPerformed(evt);
            }
        });
        sortButton = new javax.swing.JButton();
        sortButton.setText("Sort");
        sortButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortButtonActionPerformed(evt);
            }
        });
        orderedButton = new javax.swing.JButton();
        orderedButton.setText("Add ordered");
        orderedButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderedButtonActionPerformed(evt);
            }
        });
        findButton = new javax.swing.JButton();
        findButton.setText("Find first");
        findButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                findButtonActionPerformed(evt);
            }
        });
        clearButton = new javax.swing.JButton();
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        chainLabel = new javax.swing.JLabel();
        chainLabel.setText("List is empty");
        wordsLabel = new javax.swing.JLabel();
        wordsLabel.setText("Words");
        wordsField = new javax.swing.JTextField();
        wordsField.setText("Cat dog cat bird dog");
        rankButton = new javax.swing.JButton();
        rankButton.setText("Rank words");
        rankButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rankButtonActionPerformed(evt);
            }
        });
        wordField = new javax.swing.JTextField();
        wordField.setText("Bank");
        translationField = new javax.swing.JTextField();
        translationField.setText("banc");
        translateButton = new javax.swing.JButton();
        translateButton.setText("Add translation");
        translateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                translateButtonActionPerformed(evt);
            }
        });
        drawLabel = new javax.swing.JLabel();
        drawLabel.setText("Draw");
        numberField = new javax.swing.JTextField();
        numberField.setText("5");
        limitLabel = new javax.swing.JLabel();
        limitLabel.setText("Limit");
        limitField = new javax.swing.JTextField();
        limitField.setText("10");
        drawButton = new javax.swing.JButton();
        drawButton.setText("Draw numbers");
        drawButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                drawButtonActionPerformed(evt);
            }
        });
        resultLabel = new javax.swing.JLabel();
        resultLabel.setText("Ready");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addComponent(valueLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(valueField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(indexLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(indexField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(appendButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insertButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(removeButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(reverseButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sortButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(orderedButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(findButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clearButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(chainLabel, 0, 620, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(wordsLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(wordsField, 0, 340, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rankButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(wordField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(translationField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(translateButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(drawLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numberField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(limitLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(limitField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(drawButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(resultLabel, 0, 620, Short.MAX_VALUE)))
                .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(valueLabel, -2, -2, -2)
                .addComponent(valueField, -2, -2, -2)
                .addComponent(indexLabel, -2, -2, -2)
                .addComponent(indexField, -2, -2, -2)
                .addComponent(appendButton, -2, -2, -2)
                .addComponent(insertButton, -2, -2, -2)
                .addComponent(removeButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(reverseButton, -2, -2, -2)
                .addComponent(sortButton, -2, -2, -2)
                .addComponent(orderedButton, -2, -2, -2)
                .addComponent(findButton, -2, -2, -2)
                .addComponent(clearButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(chainLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(wordsLabel, -2, -2, -2)
                .addComponent(wordsField, -2, -2, -2)
                .addComponent(rankButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(wordField, -2, -2, -2)
                .addComponent(translationField, -2, -2, -2)
                .addComponent(translateButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(drawLabel, -2, -2, -2)
                .addComponent(numberField, -2, -2, -2)
                .addComponent(limitLabel, -2, -2, -2)
                .addComponent(limitField, -2, -2, -2)
                .addComponent(drawButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(resultLabel, -2, -2, -2))
                .addContainerGap()));
    }// </editor-fold>//GEN-END:initComponents

    private void appendButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_appendButtonActionPerformed
        update(() -> chain.add(value()));
    }//GEN-LAST:event_appendButtonActionPerformed

    private void insertButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertButtonActionPerformed
        update(() -> chain.insert(index(), value()));
    }//GEN-LAST:event_insertButtonActionPerformed

    private void removeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeButtonActionPerformed
        update(() -> resultLabel.setText("Removed " + chain.remove(index())));
    }//GEN-LAST:event_removeButtonActionPerformed

    private void reverseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reverseButtonActionPerformed
        update(chain::reverse);
    }//GEN-LAST:event_reverseButtonActionPerformed

    private void sortButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortButtonActionPerformed
        update(chain::sort);
    }//GEN-LAST:event_sortButtonActionPerformed

    private void orderedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderedButtonActionPerformed
        update(() -> chain.addOrdered(value()));
    }//GEN-LAST:event_orderedButtonActionPerformed

    private void findButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_findButtonActionPerformed
        update(() -> resultLabel.setText("Index " + chain.binarySearch(value())));
    }//GEN-LAST:event_findButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        update(chain::clear);
    }//GEN-LAST:event_clearButtonActionPerformed

    private void rankButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rankButtonActionPerformed
        var counts = CollectionsDrill.frequencies(wordsField.getText());
        StringBuilder result = new StringBuilder();
        for (String key : CollectionsDrill.ranking(counts)) {
            result.append(key).append(" = ").append(counts.get(key)).append("    ");
        }
        resultLabel.setText(result.toString());
    }//GEN-LAST:event_rankButtonActionPerformed

    private void translateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_translateButtonActionPerformed
        String key = wordField.getText();
        pairs.add(new String[]{key, translationField.getText()});
        var dictionary = CollectionsDrill.dictionary(pairs.toArray(new String[0][]));
        resultLabel.setText(key + "   " + dictionary.get(key));
    }//GEN-LAST:event_translateButtonActionPerformed

    private void drawButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_drawButtonActionPerformed
        update(() -> {
            int n = Integer.parseInt(numberField.getText());
            int limit = Integer.parseInt(limitField.getText());
            resultLabel.setText(CollectionsDrill.draw(n, limit, new java.util.Random()).toString());
        });
    }//GEN-LAST:event_drawButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel valueLabel;
    private javax.swing.JTextField valueField;
    private javax.swing.JLabel indexLabel;
    private javax.swing.JTextField indexField;
    private javax.swing.JButton appendButton;
    private javax.swing.JButton insertButton;
    private javax.swing.JButton removeButton;
    private javax.swing.JButton reverseButton;
    private javax.swing.JButton sortButton;
    private javax.swing.JButton orderedButton;
    private javax.swing.JButton findButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JLabel chainLabel;
    private javax.swing.JLabel wordsLabel;
    private javax.swing.JTextField wordsField;
    private javax.swing.JButton rankButton;
    private javax.swing.JTextField wordField;
    private javax.swing.JTextField translationField;
    private javax.swing.JButton translateButton;
    private javax.swing.JLabel drawLabel;
    private javax.swing.JTextField numberField;
    private javax.swing.JLabel limitLabel;
    private javax.swing.JTextField limitField;
    private javax.swing.JButton drawButton;
    private javax.swing.JLabel resultLabel;
    // End of variables declaration//GEN-END:variables
}
