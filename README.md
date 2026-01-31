# Java Cursors Project

This project demonstrates different cursor implementations in Java for traversing collections.

## Project Structure

### Enumeration/
- **EnumerationProgram.java** - Implementation and usage of Enumeration interface
  - Legacy cursor for iterating through elements of a collection
  - Read-only traversal capability

### Iterator/
- **IteratorProgram.java** - Implementation and usage of Iterator interface
  - Modern cursor for iterating through collection elements
  - Supports removal of elements during iteration
  - Replaces the legacy Enumeration interface

### List Iterator/
- **ListIteratorProgram.java** - Basic ListIterator implementation
- **ListIteratorProgramCase1.java** - ListIterator demonstration case 1
- **ListIteratorProgramCase2.java** - ListIterator demonstration case 2
- **ListIteratorProgramCase3.java** - ListIterator demonstration case 3
  - Bi-directional cursor for List collections
  - Supports forward and backward traversal
  - Allows element addition, removal, and replacement during iteration

## Cursor Types

| Cursor Type | Collection | Direction | Removal | Addition | Replacement |
|-------------|-----------|-----------|---------|----------|-------------|
| Enumeration | All | Forward | ❌ | ❌ | ❌ |
| Iterator | All | Forward | ✅ | ❌ | ❌ |
| ListIterator | List only | Bi-directional | ✅ | ✅ | ✅ |

## Overview

This project covers the three main cursor types used in Java Collections Framework:
- **Enumeration** - Legacy approach for collection traversal
- **Iterator** - Standard approach for collection traversal
- **ListIterator** - Advanced approach with bi-directional traversal for Lists
